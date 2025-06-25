package com.example.auth.data.repo.data_source

import com.example.auth.domain.model.MyUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class RemoteDataSourceImpl@Inject constructor() : RemoteDataSource {
    override suspend fun login(email: String, password: String): MyUser {
        val login = Firebase.auth
        login.signInWithEmailAndPassword(email, password).await()
        return MyUser(
            id = login.uid!!,
            username = login.currentUser!!.displayName?:"UnKnown",
            email = login.currentUser!!.email!!
        )
    }

    override suspend fun register(username: String, email: String, password: String): MyUser {
        val signup = Firebase.auth
        signup.createUserWithEmailAndPassword(email, password).await()
        return MyUser(
            id = signup.uid!!,
            username = username,
            email = signup.currentUser!!.email!!
        )
    }

    override suspend fun logout(): Boolean {
        val logout = Firebase.auth
        logout.signOut()
        return logout.currentUser==null
    }
}