package com.example.app.domain.models

data class DialogViewData(
    val title: String?=null,
    val message: String?=null,
    val positiveName: String?=null,
    val negativeName: String?=null,
    val positiveFun: (() -> Unit)?=null,
    val negativeFun: (() -> Unit)?=null
)
