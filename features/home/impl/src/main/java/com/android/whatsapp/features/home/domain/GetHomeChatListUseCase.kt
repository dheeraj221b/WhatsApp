package com.android.whatsapp.features.home.domain

import kotlinx.coroutines.flow.Flow

class GetHomeChatListUseCase(val chatRepository: ChatRepository) {

    operator fun invoke(): Flow<List<ChatListItem>> {
        return chatRepository.getChatsList()
    }
}