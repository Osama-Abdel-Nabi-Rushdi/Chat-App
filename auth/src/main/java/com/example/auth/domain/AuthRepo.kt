package com.example.auth.domain

import com.example.app.domain.models.MyUser

interface AuthRepo {
    suspend fun login(email: String, password: String): MyUser

    suspend fun register(username: String, email: String, password: String): MyUser

    suspend fun logout(): Boolean
    suspend fun addUser(user: MyUser): Boolean

}
