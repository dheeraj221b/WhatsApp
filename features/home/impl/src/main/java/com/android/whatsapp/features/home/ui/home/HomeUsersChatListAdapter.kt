package com.android.whatsapp.features.home.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.android.whatsapp.features.home.impl.databinding.HomeUsersChatItemBinding

interface ItemClickListener {
    fun onItemClick(userId: String)
}

class HomeUsersChatListAdapter(private var chatList: List<ChatUiModel> = emptyList()) :
    RecyclerView.Adapter<HomeUsersChatListAdapter.ChatViewHolder>() {
    private var itemClickListener: ItemClickListener? = null

    fun setItemClickListener(listener: ItemClickListener) {
        this.itemClickListener = listener
    }

    class ChatViewHolder(val binding: HomeUsersChatItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding =
            HomeUsersChatItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        val chat = chatList[position]
        holder.binding.tvName.text = chat.userName
        holder.binding.tvDescription.text = chat.lastMessage
        holder.binding.tvTimestamp.text = chat.timeStamp

        holder.itemView.setOnClickListener {
            itemClickListener?.onItemClick(chat.userId)
        }
    }

    override fun getItemCount(): Int = chatList.size

    fun updateData(newList: List<ChatUiModel>) {
        chatList = newList
        notifyDataSetChanged()
    }
}