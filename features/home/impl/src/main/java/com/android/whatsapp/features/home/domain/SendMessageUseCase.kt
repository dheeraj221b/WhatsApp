package com.android.whatsapp.features.home.domain

class SendMessageUseCase(private val chatRepository: ChatRepository) {
    suspend operator fun invoke(userId: String, messageText: String) {
        chatRepository.sendMessage(userId, messageText)
    }
}