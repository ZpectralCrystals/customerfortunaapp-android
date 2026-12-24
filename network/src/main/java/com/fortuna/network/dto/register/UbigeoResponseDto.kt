package com.fortuna.network.dto.register

data class UbigeoResponseDto(
    val code: String,
    val message: String,
    val data: Any? = null
)