package com.example.geminichat.data.repository

import com.example.geminichat.data.model.ChatMessage
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    suspend fun sendMessage(prompt: String): ChatMessage
    fun getChatHistory(): Flow<List<ChatMessage>>
    suspend fun clearHistory()
}
