package com.android.whatsapp.features.home.api

import com.android.whatsapp.features.home.domain.ChatRepository
import com.android.whatsapp.features.home.domain.GetChatDetailUseCase
import com.android.whatsapp.features.home.domain.GetChatMessagesUseCase
import com.android.whatsapp.features.home.domain.GetHomeChatListUseCase

interface HomeInternalApi {
    fun getHomeChatUseCase(): GetHomeChatListUseCase
    fun getChatDetailUseCase(): GetChatDetailUseCase
    fun getChatMessagesUseCase(): GetChatMessagesUseCase
}