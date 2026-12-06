package com.example.auth.data.repo.data_source

import com.example.app.domain.models.MyUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class RemoteDataSourceImpl @Inject constructor() : RemoteDataSource {
    override suspend fun login(email: String, password: String): MyUser {
        val login = Firebase.auth
        login.signInWithEmailAndPassword(email, password).await()
        return MyUser(
            id = login.uid!!,
            username = login.currentUser!!.displayName ?: login.currentUser!!.email!!.substringBefore("@"),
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
        return logout.currentUser == null
    }

    override suspend fun addUser(user: MyUser): Boolean {
        val addUser = FirebaseFirestore.getInstance().collection("users").document(user.id)
        val add = addUser.set(user)
        add.await()
        return add.isSuccessful
    }
}