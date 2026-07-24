package com.android.whatsapp.features.home.ui.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.android.whatsapp.features.home.impl.databinding.ItemChatMessageBinding

class ChatMessageAdapter(private var messages: List<ChatMessageUiModel> = emptyList()) :
    RecyclerView.Adapter<ChatMessageAdapter.MessageViewHolder>() {

    class MessageViewHolder(val binding: ItemChatMessageBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val binding =
            ItemChatMessageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MessageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val message = messages[position]
        holder.binding.tvMessage.text = message.text
        holder.binding.tvTime.text = message.timestamp

        val params = holder.binding.messageContainer.layoutParams as ViewGroup.MarginLayoutParams
        val containerParams =
            holder.binding.messageContainer.layoutParams as androidx.constraintlayout.widget.ConstraintLayout.LayoutParams

        if (message.isFromMe) {
            containerParams.horizontalBias = 1f
            holder.binding.messageContainer.setBackgroundResource(com.android.whatsapp.features.home.impl.R.drawable.bg_message)
        } else {
            containerParams.horizontalBias = 0f
            holder.binding.messageContainer.setBackgroundResource(com.android.whatsapp.features.home.impl.R.drawable.bg_message)
        }
        holder.binding.messageContainer.layoutParams = containerParams
    }

    override fun getItemCount(): Int = messages.size

    fun updateMessages(newMessages: List<ChatMessageUiModel>) {
        messages = newMessages
        notifyDataSetChanged()
    }
}