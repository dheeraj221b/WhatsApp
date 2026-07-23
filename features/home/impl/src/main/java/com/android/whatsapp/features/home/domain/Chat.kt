package com.android.whatsapp.features.home.domain

data class ChatListItem(
    val userName: String,
    val timeStamp: String,
    val lastMessage: String,
    val userId: String,
    val rawTimestamp: Long
)