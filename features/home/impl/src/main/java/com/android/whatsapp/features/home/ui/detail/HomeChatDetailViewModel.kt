package com.android.whatsapp.features.home.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.whatsapp.core.platform.getApi
import com.android.whatsapp.features.home.api.HomeInternalApi
import com.android.whatsapp.features.home.domain.Chat
import com.android.whatsapp.features.home.domain.ChatMessage
import com.android.whatsapp.features.home.utils.formatTimestamp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeChatDetailViewModel : ViewModel() {

    private val selectedChatId = MutableStateFlow<String?>(null)

    private val getChatDetailUseCase = getApi<HomeInternalApi>().getChatDetailUseCase()
    private val getChatMessagesUseCase = getApi<HomeInternalApi>().getChatMessagesUseCase()
    private val sendMessageUseCase = getApi<HomeInternalApi>().sendMessageUseCase()

    private val currentChatId = selectedChatId
        .filterNotNull()
        .distinctUntilChanged()
    private val chat = currentChatId.flatMapLatest {
        getChatDetailUseCase(it)
    }

    private val messages = currentChatId.flatMapLatest {
        getChatMessagesUseCase(it)
    }

    val uiState: StateFlow<HomeChatDetailUiState> = combine(chat, messages) { chat, messages ->
        val list = messages.map { message ->
            message.toChatMessageUiModel()
        }
        HomeChatDetailUiState(chatInfo = chat?.toChatUiModel(), messages = list)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), HomeChatDetailUiState())

    fun onEvent(event: HomeChatDetailEvent) {
        when (event) {
            is HomeChatDetailEvent.OnFetchChatDetailEvent -> {
                selectedChatId.value = event.userId
            }
            is HomeChatDetailEvent.OnSendMessage -> {
                viewModelScope.launch {
                    val userId = selectedChatId.value ?: return@launch
                    sendMessageUseCase(userId, event.message)
                }
            }
        }
    }
}

data class ChatMessageUiModel(
    val id: String,
    val text: String,
    val rawTimestamp: Long,
    val timestamp: String,
    val isFromMe: Boolean
)

data class ChatUiModel(
    val userName: String,
    val lastMessage: String,
    val userId: String,
    val rawTimestamp: Long
)

data class HomeChatDetailUiState(
    val chatInfo: ChatUiModel? = null,
    val messages: List<ChatMessageUiModel> = emptyList()
)

private fun Chat.toChatUiModel() = ChatUiModel(
    userName = userName,
    lastMessage = lastMessage,
    userId = userId,
    rawTimestamp = rawTimestamp
)

private fun ChatMessage.toChatMessageUiModel() = ChatMessageUiModel(
    id = id,
    text = text,
    rawTimestamp = timestamp,
    timestamp = formatTimestamp(timestamp),
    isFromMe = isFromMe
)
