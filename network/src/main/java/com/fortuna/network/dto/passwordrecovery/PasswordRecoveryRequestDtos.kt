package com.fortuna.network.dto.passwordrecovery

data class PasswordRecoveryRequestSmsRequestDto(
    val dni: String,
    val celular: String
)

data class PasswordRecoveryValidateSmsRequestDto(
    val dni: String,
    val codigo: String
)

data class PasswordRecoveryChangePasswordRequestDto(
    val password: String
)
