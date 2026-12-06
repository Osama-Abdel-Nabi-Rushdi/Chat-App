package com.example.app.data.repository_impl

import android.util.Log
import com.example.app.domain.ChatRepository
import com.example.app.domain.models.Chat
import com.example.app.domain.models.Message
import com.example.app.domain.models.MyUser
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class ChatRepositoryImp @Inject constructor() : ChatRepository {
    private val db = FirebaseFirestore.getInstance()
    private val users = db.collection("users")
    private val chatsCollection = db.collection("chats")
    private val messagesCollection = db.collection("messages")

    override suspend fun createChat(chat: Chat): String {
        val newDocRef = chatsCollection.document()
        chat.id = newDocRef.id
        newDocRef.set(chat).await()
        return newDocRef.id
    }

    override suspend fun getAllChat(userId: String): List<Chat> {
        val snapshot = chatsCollection
            .get()
            .await()
        return snapshot.toObjects(Chat::class.java)

    }

    override suspend fun getAllPersonChat(userId: String): List<Chat> {
        val snapshot = chatsCollection
            .whereArrayContains("participants", userId)
            .whereEqualTo("isGroup", false)
            .orderBy("lastMessageTime", Query.Direction.DESCENDING)
            .get()
            .await()

        return snapshot.toObjects(Chat::class.java)
    }

    override suspend fun getAllGroupsChat(userId: String): List<Chat> {
        val snapshot = chatsCollection
            .whereArrayContains("participants", userId)
            .whereEqualTo("isGroup", true)
            .orderBy("lastMessageTime", Query.Direction.DESCENDING)
            .get()
            .await()

        return snapshot.toObjects(Chat::class.java)
    }

    override suspend fun addMessage(message: Message, chatId: String): String {
        val newDocRef = messagesCollection.document()
        message.id = newDocRef.id
        message.chatId = chatId
        if (message.timestamp == null) message.timestamp = System.currentTimeMillis()
        newDocRef.set(message).await()

        return newDocRef.id
    }

    override fun listenToMessages(chatId: String, onMessagesUpdated: (List<Message>) -> Unit) {
        messagesCollection
            .whereEqualTo("chatId", chatId)
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Log.e("Firestore", "Listen failed: ${error.message}")
                    return@addSnapshotListener
                }

                if (snapshot != null && !snapshot.isEmpty) {
                    val messages = snapshot.toObjects(Message::class.java)
                    onMessagesUpdated(messages)
                }
            }
    }

    override suspend fun getUsers(): List<MyUser> {
        return users.get().await().toObjects(MyUser::class.java)
    }

    override fun editChat(
       chatId: String, chat: Chat
    ): Boolean {
        val edit= chatsCollection.document(chatId).set(chat)
      return edit.isSuccessful
    }

    override fun deleteChat(chatId: String): Boolean {
        val delete=chatsCollection.document(chatId).delete()
        return delete.isSuccessful
    }


//    suspend fun getChatBySearch(userId: String, query: String): List<Chat> {
//        // First get all chats where the user is a participant
//        val userChats = getAllChat(userId)
//
//        // Then filter by search query (either in group name or last message)
//        return userChats.filter { chat ->
//            (chat.isGroup && chat.groupName?.contains(query, ignoreCase = true) == true) ||
//                    (!chat.isGroup && chat.participants.any {
//                        it.contains(
//                            query,
//                            ignoreCase = true
//                        )
//                    }) ||
//                    (chat.lastMessage?.contains(query, ignoreCase = true) == true)
//        }
}
