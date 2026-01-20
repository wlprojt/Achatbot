package com.example.chatbot.data

import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("/api/chat")
    suspend fun sendMessage(
        @Body request: ChatRequest
    ): ChatResponse
}