package com.android.whatsapp.features.home.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.android.whatsapp.features.home.impl.databinding.HomeUsersChatItemBinding
import com.android.whatsapp.features.home.domain.ChatListItem

class HomeUsersChatListAdapter(private var chatList: List<ChatListItem> = emptyList()) :
    RecyclerView.Adapter<HomeUsersChatListAdapter.ChatViewHolder>() {

    class ChatViewHolder(val binding: HomeUsersChatItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = HomeUsersChatItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        val chat = chatList[position]
        holder.binding.tvName.text = chat.userName
        holder.binding.tvDescription.text = chat.lastMessage
        holder.binding.tvTimestamp.text = chat.timeStamp
    }

    override fun getItemCount(): Int = chatList.size

    fun updateData(newList: List<ChatListItem>) {
        chatList = newList
        notifyDataSetChanged()
    }
}