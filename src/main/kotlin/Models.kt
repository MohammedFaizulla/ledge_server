package com.faizulla

import kotlinx.serialization.Serializable

@Serializable
data class SignupRequest(
    val userName: String,
    val email:String,
    val password:String
)