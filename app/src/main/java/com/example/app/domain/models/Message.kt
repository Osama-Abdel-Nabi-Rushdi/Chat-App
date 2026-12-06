package com.example.app.domain.models


data class Message(
    var id: String = "",
    var chatId: String = "",
    var sender: MyUser? = null,
    var receiver: String? = null,
    var text: String = "",
    var timestamp: Long? = null

)