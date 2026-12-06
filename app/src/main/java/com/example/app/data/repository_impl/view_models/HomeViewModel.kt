package com.example.app.data.repository_impl.view_models

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.app.base.BaseViewModel
import com.example.app.domain.ChatRepository
import com.example.app.domain.models.Chat
import com.example.app.domain.models.DialogViewData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : BaseViewModel() {
    val allChatAdapterList = MutableLiveData<List<Chat>>()
    val editChat = MutableLiveData<Boolean>()
    val deleteChat = MutableLiveData<Boolean>()


    fun getAllChat(userId: String) {
        viewModelScope.launch {
            showLoading.value = true
            try {
                val list = chatRepository.getAllChat(userId)
                Log.d("KKK", "getAllChat:$list ")
                allChatAdapterList.postValue(list)
                showLoading.value = false
            } catch (e: Throwable) {
                showLoading.value = false
                showDialog.value = DialogViewData(message = e.localizedMessage)
                Log.d("KKK", "getAllChat: ${e.localizedMessage}")
            }
        }
    }

    fun editChat(chatId: String, chat: Chat) {
        viewModelScope.launch {
            showLoading.value = true
            try {
                val success = chatRepository.editChat(chatId, chat)
                editChat.value = success
                showLoading.value = false
            } catch (e: Exception) {
                showDialog.value = DialogViewData(message = e.localizedMessage)
                showLoading.value = false
            }
        }
    }
     fun deleteChat(chatId: String) {
         viewModelScope.launch {
             showLoading.value = true
             try {
                 val success = chatRepository.deleteChat(chatId)
                 deleteChat.value = success
                 showLoading.value = false
             } catch (e: Exception) {
                 showDialog.value = DialogViewData(message = e.localizedMessage)
                 showLoading.value = false
             }
         }
     }


}