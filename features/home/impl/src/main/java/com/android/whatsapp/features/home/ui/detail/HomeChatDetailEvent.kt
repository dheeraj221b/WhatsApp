package com.android.whatsapp.features.home.ui.detail

sealed interface HomeChatDetailEvent {
    data class OnFetchChatDetailEvent(val userId: String) : HomeChatDetailEvent
    data class OnSendMessage(val message: String) : HomeChatDetailEvent
}