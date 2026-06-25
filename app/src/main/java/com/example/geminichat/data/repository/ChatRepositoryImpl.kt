package com.example.geminichat.data.repository

import com.example.geminichat.BuildConfig
import com.example.geminichat.data.model.ChatMessage
import com.example.geminichat.data.model.Sender
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ChatRepositoryImpl : ChatRepository {

    // Using gemini-2.5-flash as requested by the user.
    private val generativeModel = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = BuildConfig.GEMINI_API_KEY
    )

    private val _chatHistory = MutableStateFlow<List<ChatMessage>>(emptyList())

    override fun getChatHistory(): Flow<List<ChatMessage>> = _chatHistory.asStateFlow()

    override suspend fun sendMessage(prompt: String): ChatMessage {
        // Add user message to history
        val userMsg = ChatMessage(text = prompt, sender = Sender.USER)
        _chatHistory.value = _chatHistory.value + userMsg

        // Check if API Key is valid / set
        if (BuildConfig.GEMINI_API_KEY.isBlank() || BuildConfig.GEMINI_API_KEY == "YOUR_GEMINI_API_KEY_HERE") {
            throw IllegalStateException(
                "API Key is missing or not configured. Please add GEMINI_API_KEY to your local.properties file."
            )
        }

        try {
            val response = generativeModel.generateContent(prompt)
            val replyText = response.text ?: throw Exception("Gemini returned an empty response")

            // Add AI message to history
            val aiMsg = ChatMessage(text = replyText, sender = Sender.AI)
            _chatHistory.value = _chatHistory.value + aiMsg
            return aiMsg
        } catch (e: Exception) {
            val isSerializationError = e.message?.contains("SerializationException") == true ||
                    e.message?.contains("MissingFieldException") == true ||
                    e.message?.contains("GRpcError") == true ||
                    e.stackTraceToString().contains("serialization")
            if (isSerializationError) {
                throw IllegalStateException("API Key Error: The GEMINI_API_KEY in your local.properties file appears to be invalid or expired. Please update it with a valid Gemini API key from Google AI Studio.")
            }
            throw e
        }
    }

    override suspend fun clearHistory() {
        _chatHistory.value = emptyList()
    }
}
