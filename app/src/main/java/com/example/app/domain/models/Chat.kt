package com.example.app.domain.models

import java.io.Serializable

data class Chat(
    var id: String = "",
    var chatName:String="",
    val participants: List<String> = emptyList(),
    val isGroup: Boolean = false,
   // val groupName: String? = null,
    var senderId:String?=null,
    var receiverId:String?=null,
    var createdAt: Long = 0,
    var lastMessage: String? = null,
    var lastMessageTime: Long? = null
):Serializable