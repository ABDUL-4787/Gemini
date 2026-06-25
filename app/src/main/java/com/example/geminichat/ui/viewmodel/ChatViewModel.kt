package com.example.geminichat.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.geminichat.data.model.ChatMessage
import com.example.geminichat.data.repository.ChatRepository
import com.example.geminichat.data.repository.ChatRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.geminichat.assistant.AssistantAction
import com.example.geminichat.assistant.CommandProcessor
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow


sealed interface ChatUiState {
    data object Idle : ChatUiState
    data object Loading : ChatUiState
    data class Error(val message: String) : ChatUiState
}

class ChatViewModel(
    private val repository: ChatRepository = ChatRepositoryImpl()
) : ViewModel() {

    private val commandProcessor = CommandProcessor()

    private val _actionEvent = MutableSharedFlow<AssistantAction>()
    val actionEvent = _actionEvent.asSharedFlow()

    val chatHistory = repository.getChatHistory()

    private val _uiState = MutableStateFlow<ChatUiState>(ChatUiState.Idle)
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    fun sendMessage(prompt: String) {
        val trimmedPrompt = prompt.trim()
        if (trimmedPrompt.isBlank()) return

        val action = commandProcessor.process(trimmedPrompt)
        if (action != null) {
            viewModelScope.launch {
                _actionEvent.emit(action)
            }
            return
        }

        viewModelScope.launch {
            _uiState.value = ChatUiState.Loading
            try {
                repository.sendMessage(trimmedPrompt)
                _uiState.value = ChatUiState.Idle
            } catch (e: Exception) {
                _uiState.value = ChatUiState.Error(
                    e.localizedMessage ?: "An unexpected error occurred."
                )
            }
        }
    }

    fun dismissError() {
        _uiState.value = ChatUiState.Idle
    }

    fun clearChat() {
        viewModelScope.launch {
            repository.clearHistory()
            _uiState.value = ChatUiState.Idle
        }
    }
}
