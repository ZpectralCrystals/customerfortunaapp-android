package com.fortuna.network.dto.register

data class UserDataDniResponseDto(
    val data: UserDataDniDto?,
    val code: String,
    val message: String
)

data class UserDataDniDto(
    val dni: String,
    val nombres: String,
    val apellidos: String
)