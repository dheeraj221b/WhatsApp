package com.android.whatsapp.features.home.domain

data class Chat(
    val userName: String,
    val lastMessage: String,
    val userId: String,
    val rawTimestamp: Long
)

data class ChatMessage(
    val id: String,
    val text: String,
    val timestamp: Long,
    val isFromMe: Boolean
)
