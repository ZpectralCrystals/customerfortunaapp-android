package com.fortuna.domain.model

data class RegisterUserResult(
    val code: String,
    val message: String,
    val data: Any? = null
)