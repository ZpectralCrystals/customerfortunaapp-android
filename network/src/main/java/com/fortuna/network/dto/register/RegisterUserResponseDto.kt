package com.fortuna.network.dto.register

data class RegisterUserResponseDto(
    val data: RegisterUserDataDto?,
    val code: String,
    val message: String
)

data class RegisterUserDataDto(
    val codigo: String,
    val mensaje: String
)