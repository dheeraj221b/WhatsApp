package com.android.whatsapp.features.home.domain

import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun getChatsList(): Flow<List<Chat>>
    fun getChatById(userId: String): Flow<Chat?>
    fun getChatMessages(userId: String): Flow<List<ChatMessage>>
    suspend fun sendMessage(userId: String, messageText: String)
}