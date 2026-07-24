package com.android.whatsapp.features.home.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.whatsapp.core.platform.getApi
import com.android.whatsapp.features.home.api.HomeInternalApi
import com.android.whatsapp.features.home.utils.formatTimestamp
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlin.collections.map

class HomeUsersChatListViewModel : ViewModel() {

    private val getHomeChatListUseCase = getApi<HomeInternalApi>().getHomeChatUseCase()

    val uiState: StateFlow<HomeUsersChatListUiState> = getHomeChatListUseCase().map { it ->
        val list = it.map { chat ->
            ChatUiModel(
                userName = chat.userName,
                rawTimeStamp = chat.rawTimestamp,
                timeStamp = formatTimestamp(chat.rawTimestamp),
                lastMessage = chat.lastMessage,
                userId = chat.userId, // Using name as ID for now
            )
        }.sortedByDescending { it.rawTimeStamp }
        HomeUsersChatListUiState(list, false, false)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(),
        initialValue = HomeUsersChatListUiState(emptyList(), false, false)
    )
}

data class ChatUiModel(
    val userName: String,
    val timeStamp: String,
    val rawTimeStamp: Long,
    val lastMessage: String,
    val userId: String,
)

data class HomeUsersChatListUiState(
    val chatListItems: List<ChatUiModel>,
    val isError: Boolean,
    val inInitialLoading: Boolean
)