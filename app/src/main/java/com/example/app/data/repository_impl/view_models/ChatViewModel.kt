package com.example.app.data.repository_impl.view_models

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.app.base.BaseViewModel
import com.example.app.domain.ChatRepository
import com.example.app.domain.models.Chat
import com.example.app.domain.models.DialogViewData
import com.example.app.domain.models.MyUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : BaseViewModel() {
    val stateShow = MutableLiveData<StateShow>()

    fun createChat(chat: Chat) {
        viewModelScope.launch {
            showLoading.value = true
            try {
                val chatId = chatRepository.createChat(chat)
                chat.id = chatId
                Log.d("kkk", "createChat:$chatId ")
                stateShow.postValue(StateShow.SuccessChatCreated(chat))
                showLoading.value = false
            } catch (e: Throwable) {
                showDialog.value = DialogViewData(message = e.localizedMessage)
                Log.d("kkk", "createChat: ${e.localizedMessage}")
            }
        }
    }
    fun getAllUsers() {
        viewModelScope.launch {
            stateShow.postValue(StateShow.Loading)
            try {
                val user = chatRepository.getUsers().toSet().toList()
                stateShow.postValue(StateShow.SuccessGet(user))
            } catch (e: Exception) {
                stateShow.postValue(StateShow.Error(e.localizedMessage!!))
            }
        }
    }

   // fun addChat(email: String) {
//        viewModelScope.launch {
//            val receiverId =chatRepository.createChat(Chat())
//        }
//    }

    sealed class StateShow {
        data object Loading : StateShow()
        data class SuccessGet(val users: List<MyUser>) : StateShow()
        data class SuccessChatCreated(val chat: Chat) : StateShow()
        data class Error(val message: String) : StateShow()

    }
}