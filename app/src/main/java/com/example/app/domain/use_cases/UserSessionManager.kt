package com.example.app.domain.use_cases

import android.content.Context
import android.util.Log
import androidx.appcompat.app.AppCompatActivity.MODE_PRIVATE
import com.example.app.domain.models.MyUser
import com.example.app.ui.Constants
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class UserSessionManager @Inject constructor(@ApplicationContext private val context: Context) {
    private val prefs = context.getSharedPreferences(Constants.SHARED_NAME_GET_USER, MODE_PRIVATE)

    fun getUser(): MyUser {
        val userId = prefs.getString(Constants.SHARED_KEY_GET_USER, null)
        Log.d("kkk", "getUserId:$userId ")
        return Gson().fromJson(userId, MyUser::class.java)
            ?: throw IllegalStateException("User ID not found in shared preferences")
    }
}