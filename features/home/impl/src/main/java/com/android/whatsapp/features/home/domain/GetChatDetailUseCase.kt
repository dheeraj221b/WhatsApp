package com.android.whatsapp.features.home.domain

import kotlinx.coroutines.flow.Flow

class GetChatDetailUseCase(private val chatRepository: ChatRepository) {
    operator fun invoke(userId: String): Flow<Chat?> {
        return chatRepository.getChatById(userId)
    }
}