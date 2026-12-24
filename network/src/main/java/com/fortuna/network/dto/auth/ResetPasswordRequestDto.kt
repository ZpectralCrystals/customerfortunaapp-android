package com.fortuna.network.dto.auth

/**
 * Request DTO for resetting password
 * 
 * @property dni User's DNI
 * @property resetToken Token received after OTP validation
 * @property newPassword The new password to set
 */
data class ResetPasswordRequestDto(
    val dni: String,
    val resetToken: String,
    val password: String
)
