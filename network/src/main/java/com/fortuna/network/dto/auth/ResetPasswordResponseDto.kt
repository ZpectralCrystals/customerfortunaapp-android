package com.fortuna.network.dto.auth

import com.fortuna.network.dto.ApiResponse

/**
 * Response DTO for reset password operation
 */
typealias ResetPasswordResponseDto = ApiResponse<ResetPasswordDataDto?>

/**
 * Data returned after password reset
 * 
 * @property success Whether the password was reset successfully
 * @property message Backend message to display
 */
data class ResetPasswordDataDto(
    val success: Boolean? = null,
    val message: String? = null
)
