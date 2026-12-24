
package com.fortuna.domain.usecase

import com.fortuna.domain.repository.AuthRepository
import com.fortuna.domain.util.Result

/**
 * Use case for resetting user password
 * 
 * Requires the resetToken obtained from ValidateRecoveryOtpUseCase
 */
class ResetPasswordUseCase(
    private val authRepository: AuthRepository
) {

    /**
     * Reset the user's password
     * 
     * @param dni User's DNI
     * @param resetToken Token obtained from OTP validation
     * @param newPassword The new password to set
     * @return Result indicating success or error
     */
    suspend operator fun invoke(
        dni: String, 
        resetToken: String, 
        newPassword: String
    ): Result<Unit> {
        return authRepository.resetPassword(dni, resetToken, newPassword)
    }
}