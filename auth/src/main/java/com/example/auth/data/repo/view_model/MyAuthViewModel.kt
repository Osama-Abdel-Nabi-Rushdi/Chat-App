package com.example.auth.data.repo.view_model

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app.domain.models.MyUser
import com.example.auth.domain.AuthRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyAuthViewModel @Inject constructor(
    private val authRepo: AuthRepo,
) : ViewModel() {
    val stateShow = MutableLiveData<StateShow>()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            stateShow.postValue(StateShow.Loading)
            try {
                val user = authRepo.login(email, password)
                stateShow.postValue(StateShow.Success(user))
            } catch (e: Exception) {
                stateShow.postValue(StateShow.Error(e.localizedMessage!!))
            }
        }
    }

    fun signUp(userName: String, email: String, password: String) {
        viewModelScope.launch {
            stateShow.postValue(StateShow.Loading)
            try {
                val user = authRepo.register(userName, email, password)
                stateShow.postValue(StateShow.Success(user))
            } catch (e: Exception) {
                stateShow.postValue(StateShow.Error(e.localizedMessage!!))
                Log.d("kkk", "signUp:${e} ")
            }
        }
    }

     fun addUser(user: MyUser) {
        viewModelScope.launch {
            stateShow.postValue(StateShow.Loading)
            try {
                val added = authRepo.addUser(user)
                stateShow.postValue(StateShow.SuccessAdded(added))
            } catch (e: Exception) {
                stateShow.postValue(StateShow.Error(e.localizedMessage!!))
            }
        }
    }

    sealed class StateShow {
        data object Loading : StateShow()
        data class Success(val user: MyUser) : StateShow()
        data class SuccessAdded(val added: Boolean) : StateShow()
        data class Error(val message: String) : StateShow()

    }
}