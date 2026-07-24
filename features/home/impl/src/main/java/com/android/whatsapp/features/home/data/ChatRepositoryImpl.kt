package com.android.whatsapp.features.home.data

import com.android.whatsapp.features.home.domain.Chat
import com.android.whatsapp.features.home.domain.ChatMessage
import com.android.whatsapp.features.home.domain.ChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ChatRepositoryImpl : ChatRepository {
    override fun getChatsList(): Flow<List<Chat>> {
        return flow {
            val currentTime = System.currentTimeMillis()
            val mockData = List(30) { index ->
                Chat(
                    userId = "" + index,
                    userName = "User ${index + 1}",
                    lastMessage = "Last message from User ${index + 1} will be displayed here.",
                    rawTimestamp = currentTime,
                )
            }
            emit(mockData)
        }
    }

    override fun getChatById(userId: String): Flow<Chat?> {
        return flow {
            emit(
                Chat(
                    userId = userId,
                    userName = "User ${userId.toInt() + 1}",
                    lastMessage = "Last message from User ${userId.toInt() + 1}",
                    rawTimestamp = System.currentTimeMillis(),
                )
            )
        }
    }

    override fun getChatMessages(userId: String): Flow<List<ChatMessage>> {
        return flow {
            val messages = List(15) { index ->
                ChatMessage(
                    id = index.toString(),
                    text = "Message $index for user $userId",
                    timestamp = System.currentTimeMillis() - (index * 1000 * 60 * 10),
                    isFromMe = index % 2 == 0
                )
            }
            emit(messages)
        }
    }

    override suspend fun sendMessage(userId: String, messageText: String) {
        // Mock implementation
        println("Sending message to $userId: $messageText")
    }
}