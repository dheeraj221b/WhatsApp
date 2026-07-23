package com.android.whatsapp.features.home.data

import com.android.whatsapp.features.home.domain.ChatListItem
import com.android.whatsapp.features.home.domain.ChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ChatRepositoryImpl : ChatRepository {
    override fun getChatsList(): Flow<List<ChatListItem>> {
        return flow {
            val currentTime = System.currentTimeMillis()
            val mockData = List(20) { index ->
                ChatListItem(
                    userId = "" + index,
                    userName = "User ${index + 1}",
                    lastMessage = "Last message from User ${index + 1} will be displayed here.",
                    rawTimestamp = currentTime,
                    timeStamp = formatTimestamp(currentTime - (index * 1000 * 60 * 10)) // Each user 10 minutes apart
                )
            }
            emit(mockData)
        }
    }

    private fun formatTimestamp(timestamp: Long): String {
        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }
}