package com.example.app.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.app.R
import com.example.app.databinding.PersonChatItemBinding
import com.example.app.domain.models.Chat


class PersonChatAdapter(
    private val itemOnClick: (item: Chat) -> Unit,
    val editClick: (chatId: String, chat: Chat) -> Unit,
    val deleteChat: (chatId: String) -> Unit
) :
    ListAdapter<Chat, PersonChatAdapter.PersonChatViewHolder>(ChatDiffCallback()) {
    class PersonChatViewHolder(val binding: PersonChatItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    class ChatDiffCallback : DiffUtil.ItemCallback<Chat>() {
        override fun areItemsTheSame(oldItem: Chat, newItem: Chat): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Chat, newItem: Chat): Boolean {
            return oldItem == newItem
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonChatViewHolder {
        val binding =
            PersonChatItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PersonChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PersonChatViewHolder, position: Int) {
        val chat = getItem(position)
        holder.binding.chatName.text = chat.chatName
        holder.binding.lastMessage.text = chat.lastMessage
        holder.binding.root.setOnClickListener { itemOnClick.invoke(chat) }
        holder.binding.root.setOnLongClickListener { view ->
            val popup = PopupMenu(view.context, view)
            popup.menuInflater.inflate(R.menu.chat_select_menu, popup.menu)

            popup.setOnMenuItemClickListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.edit -> {
                        editClick.invoke(chat.id, chat)
                        true
                    }

                    R.id.delete -> {
                        deleteChat.invoke(chat.id)
                        true
                    }

                    else -> false
                }

            }
            popup.show()
            true
        }

    }
}