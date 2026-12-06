package com.example.app.domain

import com.example.app.domain.models.Chat
import com.example.app.domain.models.Message
import com.example.app.domain.models.MyUser

interface ChatRepository {

    suspend fun createChat(chat: Chat): String

    suspend fun getAllChat(userId: String): List<Chat>

    suspend fun getAllPersonChat(userId: String): List<Chat>

    suspend fun getAllGroupsChat(userId: String): List<Chat>

    suspend fun addMessage(message: Message, chatId: String): String
    fun listenToMessages(chatId: String, onMessagesUpdated: (List<Message>) -> Unit)
    //  suspend fun getMessages(chatId: String): List<Message>

    suspend fun getUsers(): List<MyUser>
    fun editChat(chatId: String, chat: Chat):Boolean
    fun deleteChat(chatId: String): Boolean

//  suspend fun getChatBySearch(userId: String, query: String): List<Chat>

}