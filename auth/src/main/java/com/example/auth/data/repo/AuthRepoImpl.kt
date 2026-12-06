package com.example.auth.data.repo

import com.example.app.domain.models.MyUser
import com.example.auth.data.repo.data_source.RemoteDataSource
import com.example.auth.domain.AuthRepo
import javax.inject.Inject

class AuthRepoImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val connectivity: Connectivity
) : AuthRepo {
    override suspend fun login(email: String, password: String): MyUser {
        return if (connectivity.isOnline())
            remoteDataSource.login(email, password)
        else
            throw Exception("No internet connection")
    }

    override suspend fun register(username: String, email: String, password: String): MyUser {
        return if (connectivity.isOnline())
            remoteDataSource.register(username, email, password)
        else
            throw Exception("No internet connection")
    }

    override suspend fun logout(): Boolean {
        return if (connectivity.isOnline())
            remoteDataSource.logout()
        else
            throw Exception("No internet connection")
    }

    override suspend fun addUser(user: MyUser): Boolean {
        return if (connectivity.isOnline())
            remoteDataSource.addUser(user)
        else
            throw Exception("No internet connection")
    }
}