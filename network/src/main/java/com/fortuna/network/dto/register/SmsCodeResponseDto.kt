package com.fortuna.network.dto.register

data class SmsCodeResponseDto(
    val code: String,
    val message: String,
    val data: Any? = null
)