package com.android.whatsapp.features.home.domain

import kotlinx.coroutines.flow.Flow

class GetHomeChatListUseCase(private val chatRepository: ChatRepository) {

    operator fun invoke(): Flow<List<Chat>> {
        return chatRepository.getChatsList()
    }
}