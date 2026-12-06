package com.example.app.base

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.app.domain.models.DialogViewData

open class BaseViewModel:ViewModel() {
    val showLoading=MutableLiveData<Boolean>()
    val showDialog=MutableLiveData<DialogViewData>()
}