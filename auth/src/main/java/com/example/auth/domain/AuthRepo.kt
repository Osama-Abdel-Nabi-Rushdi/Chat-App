package com.example.auth.domain

import com.example.auth.domain.model.MyUser

interface AuthRepo {
    suspend fun login(email: String, password: String): MyUser

   suspend fun register(username:String,email: String, password: String): MyUser

   suspend fun logout():Boolean

}
