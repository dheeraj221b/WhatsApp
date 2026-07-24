package com.android.whatsapp.features.home.api

import com.android.whatsapp.features.home.data.ChatRepositoryImpl
import com.android.whatsapp.features.home.domain.ChatRepository
import com.android.whatsapp.features.home.domain.GetChatDetailUseCase
import com.android.whatsapp.features.home.domain.GetChatMessagesUseCase
import com.android.whatsapp.features.home.domain.GetHomeChatListUseCase
import com.android.whatsapp.features.home.domain.SendMessageUseCase

class HomeInternalApiImpl() : HomeInternalApi {
    private val chatRepository: ChatRepository by lazy { ChatRepositoryImpl() }

    override fun getHomeChatUseCase(): GetHomeChatListUseCase {
        return GetHomeChatListUseCase(chatRepository)
    }

    override fun getChatDetailUseCase(): GetChatDetailUseCase {
        return GetChatDetailUseCase(chatRepository)
    }

    override fun getChatMessagesUseCase(): GetChatMessagesUseCase {
        return GetChatMessagesUseCase(chatRepository)
    }

    override fun sendMessageUseCase(): SendMessageUseCase {
        return SendMessageUseCase(chatRepository)
    }
}