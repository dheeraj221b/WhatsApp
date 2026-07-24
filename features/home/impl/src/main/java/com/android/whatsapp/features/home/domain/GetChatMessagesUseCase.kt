package com.android.whatsapp.features.home.domain

import kotlinx.coroutines.flow.Flow

class GetChatMessagesUseCase(private val chatRepository: ChatRepository) {
    operator fun invoke(userId: String): Flow<List<ChatMessage>> {
        return chatRepository.getChatMessages(userId)
    }
}