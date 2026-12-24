package com.fortuna.domain.usecase

import com.fortuna.domain.repository.AuthRepository
import com.fortuna.domain.util.Result

/**
 * Use case for validating OTP code during password recovery
 * 
 * Returns the resetToken needed for ResetPasswordUseCase
 */
class ValidateRecoveryOtpUseCase(
    private val authRepository: AuthRepository
) {

    /**
     * Validate the OTP code and get the reset token
     * 
     * @param dni User's DNI
     * @param code OTP code received via SMS
     * @return Result containing the resetToken if successful
     */
    suspend operator fun invoke(dni: String, code: String): Result<String> {
        return authRepository.validateRecoveryOtp(dni, code)
    }
}
