package com.example.auth.data.repo.data_source

import com.example.app.domain.models.MyUser

interface RemoteDataSource {
    suspend fun login(email: String, password: String): MyUser

    suspend fun register(username:String,email: String, password: String): MyUser

    suspend fun logout():Boolean

    suspend fun addUser(user: MyUser):Boolean

}
