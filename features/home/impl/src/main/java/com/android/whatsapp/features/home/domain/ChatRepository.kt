package com.android.whatsapp.features.home.domain

import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun getChatsList(): Flow<List<ChatListItem>>
}