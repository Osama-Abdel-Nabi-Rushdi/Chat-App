package com.example.auth.data.repo.data_source

import com.example.auth.domain.model.MyUser

interface RemoteDataSource {
    suspend fun login(email: String, password: String): MyUser

    suspend fun register(username:String,email: String, password: String): MyUser

    suspend fun logout():Boolean
}
