package com.example.app.domain.models

import java.io.Serializable

data class MyUser(val id: String = "", val username: String? = "", val email: String? = "") :
    Serializable
