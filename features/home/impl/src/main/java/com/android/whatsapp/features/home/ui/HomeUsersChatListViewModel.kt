package com.android.whatsapp.features.home.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.whatsapp.core.platform.getApi
import com.android.whatsapp.features.home.api.HomeInternalApi
import com.android.whatsapp.features.home.domain.ChatListItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.collections.map

class HomeUsersChatListViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUsersChatListUiState(emptyList(), false, true))
    val uiState: StateFlow<HomeUsersChatListUiState> = _uiState.asStateFlow()

    private val getHomeChatListUseCase = getApi<HomeInternalApi>().getHomeChatUseCase()

    init {
        onEvent(HomeChatListEvents.GetChatList)
    }

    fun onEvent(events: HomeChatListEvents) {
        when (events) {
            is HomeChatListEvents.GetChatList -> {
                fetchChatList()
            }
        }
    }

    private fun fetchChatList() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(inInitialLoading = true)
            getHomeChatListUseCase().collect { chats ->
                val chatItems = chats.map { chat ->
                    ChatListItem(
                        userName = chat.userName,
                        timeStamp = chat.timeStamp,
                        lastMessage = chat.lastMessage,
                        userId = chat.userId, // Using name as ID for now
                        rawTimestamp = chat.rawTimestamp
                    )
                }.sortedByDescending { it.rawTimestamp }

                _uiState.value = _uiState.value.copy(
                    chatListItems = chatItems,
                    inInitialLoading = false,
                    isError = false
                )
            }
        }
    }
}

data class HomeUsersChatListUiState(
    val chatListItems: List<ChatListItem>,
    val isError: Boolean,
    val inInitialLoading: Boolean
)

sealed interface HomeChatListEvents {
    data object GetChatList : HomeChatListEvents
}