package com.fortuna.network.dto.passwordrecovery

data class PasswordRecoveryValidateSmsResponseDto(
    val data: PasswordRecoveryTokenDto?,
    val code: String,
    val message: String
)

data class PasswordRecoveryTokenDto(
    val token: String?
)

