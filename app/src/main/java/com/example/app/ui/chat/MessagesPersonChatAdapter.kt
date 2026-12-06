package com.example.app.ui.chat

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.example.app.databinding.ReceivedMessageItemBinding
import com.example.app.databinding.SendMessageItemBinding
import com.example.app.domain.models.Message
import com.example.app.ui.Utils.formatTimeLikeWhatsApp


class MessagesPersonChatAdapter(
    val userId: String,
    private val itemOnClick: (item: Message) -> Unit
) :
    ListAdapter<Message, ViewHolder>(ChatDiffCallback()) {

    class SendMessageViewHolder(val binding: SendMessageItemBinding) :
        ViewHolder(binding.root)

    class ReceivedMessageViewHolder(val binding: ReceivedMessageItemBinding) :
        ViewHolder(binding.root)

    class ChatDiffCallback : DiffUtil.ItemCallback<Message>() {
        override fun areItemsTheSame(oldItem: Message, newItem: Message): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Message, newItem: Message): Boolean {
            return oldItem == newItem
        }
    }

    override fun getItemViewType(position: Int): Int {
        val message = getItem(position)

        val senderId = message.sender?.id
        Log.d("kkk", "getItemViewType: senderId=$senderId, currentUserId=$userId")

        return if (senderId != null && senderId == userId) {
            1 // sent
        } else {
            2 // received
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (viewType == 1) {
            val binding =
                SendMessageItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return SendMessageViewHolder(binding)
        } else {
            val binding = ReceivedMessageItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            return ReceivedMessageViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val message = getItem(position)
        if (holder.itemViewType == 1) {
            holder as SendMessageViewHolder
            holder.binding.sentMessageText.text = message.text
            message.timestamp?.let {
                holder.binding.sentMessageTime.text = formatTimeLikeWhatsApp(it)
            }
            holder.binding.root.setOnClickListener { itemOnClick.invoke(message) }
            holder.binding.sentMessageAvatar.setOnClickListener { itemOnClick.invoke(message) }
            holder.binding.sentMessageContainer.setOnClickListener { itemOnClick.invoke(message) }

        } else {
            holder as ReceivedMessageViewHolder
            holder.binding.receivedMessageText.text = message.text
            message.timestamp?.let {
                holder.binding.receivedMessageTime.text = formatTimeLikeWhatsApp(it)
            }
            holder.binding.root.setOnClickListener { itemOnClick.invoke(message) }
            holder.binding.receivedMessageAvatar.setOnClickListener { itemOnClick.invoke(message) }
            holder.binding.receivedMessageContainer.setOnClickListener { itemOnClick.invoke(message) }
            holder.binding.receivedMessageAvatar.setOnClickListener { itemOnClick.invoke(message) }
            holder.binding.receivedMessageSender.text = message.sender?.username ?: message.sender?.email?.substringBefore("@")

        }
    }


}