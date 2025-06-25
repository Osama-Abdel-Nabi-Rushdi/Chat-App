package com.example.auth.data.repo.view_model

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.auth.domain.AuthRepo
import com.example.auth.domain.model.MyUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyAuthViewModel @Inject constructor(
    private val authRepo: AuthRepo
) : ViewModel() {
    val stateShow = MutableLiveData<StateShow>()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            stateShow.postValue(StateShow.Loading)
            try {
                val user = authRepo.login(email, password)
                stateShow.postValue(StateShow.Success(user))
            } catch (e: Exception) {
                stateShow.postValue(StateShow.Error(e.message!!))
            }
        }
    }
    fun signUp(userName:String,email: String, password: String) {
        viewModelScope.launch {
            stateShow.postValue(StateShow.Loading)
            try {
                val user = authRepo.register(userName,email, password)
                stateShow.postValue(StateShow.Success(user))
            } catch (e: Exception) {
                stateShow.postValue(StateShow.Error(e.message!!))
            }
        }
    }


    sealed class StateShow {
        data object Loading : StateShow()
        data class Success(val user: MyUser) : StateShow()
        data class Error(val message: String) : StateShow()

    }
}