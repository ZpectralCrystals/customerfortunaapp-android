package com.fortuna.network.dto.register

data class ValidateSmsResponseDto(
    val data: ValidateSmsDataDto?,
    val code: String,
    val message: String
)

data class ValidateSmsDataDto(
    val codigo: String,
    val mensaje: String
)