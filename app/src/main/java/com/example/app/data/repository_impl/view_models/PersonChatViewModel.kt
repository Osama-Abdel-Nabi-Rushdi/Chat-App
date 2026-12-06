package com.example.app.data.repository_impl.view_models

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.app.base.BaseViewModel
import com.example.app.data.repository_impl.ChatRepositoryImp
import com.example.app.domain.models.DialogViewData
import com.example.app.domain.models.Message
import kotlinx.coroutines.launch

class PersonChatViewModel : BaseViewModel() {
    private val chatRepository = ChatRepositoryImp()
    val personMassagesChatAdapterList = MutableLiveData<List<Message>>()

    fun addMessage(message: Message,chatId: String) {
        viewModelScope.launch {
            showLoading.value = true
            try {
                val messageId = chatRepository.addMessage(message,chatId)
                Log.d("kkk", "addMessage:$messageId ")
                showLoading.value = false
            } catch (e: Throwable) {
                showDialog.value = DialogViewData(message = e.localizedMessage)
                Log.d("kkk", "addMessage: ${e.localizedMessage}")
            }
        }
    }

    fun getAllMessages(chatId:String) {
        chatRepository.listenToMessages(chatId) { messageList ->
            personMassagesChatAdapterList.postValue(messageList)
        }
    }

    fun getUserById(userId:String){
}
}