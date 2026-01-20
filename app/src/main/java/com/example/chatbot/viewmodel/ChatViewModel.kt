package com.example.chatbot.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chatbot.data.ChatRequest
import com.example.chatbot.model.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID

data class ChatMessage(
    val text: String,
    val isUser: Boolean
)

class ChatViewModel : ViewModel() {

    private val sessionId = UUID.randomUUID().toString()

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun sendMessage(text: String) {
        _messages.value += ChatMessage(text, true)

        viewModelScope.launch {
            _isLoading.value = true

            try {
                val response = ApiClient.api.sendMessage(
                    ChatRequest(text, sessionId)
                )
                _messages.value += ChatMessage(response.reply, false)
            } catch (e: Exception) {
                _messages.value += ChatMessage(
                    "Error: ${e.message}",
                    false
                )
            } finally {
                _isLoading.value = false
            }
        }
    }
}
