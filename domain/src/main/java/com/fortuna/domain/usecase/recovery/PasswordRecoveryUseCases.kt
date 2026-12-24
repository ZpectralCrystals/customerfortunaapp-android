package com.fortuna.domain.usecase.recovery

import com.fortuna.domain.repository.PasswordRecoveryRepository
import com.fortuna.domain.util.Result

/**
 * STEP 1: Request SMS code for password recovery
 */
class RequestRecoverySmsUseCase(
    private val repository: PasswordRecoveryRepository
) {
    suspend operator fun invoke(dni: String, celular: String): Result<Unit> {
        return repository.requestSmsCode(dni, celular)
    }
}

/**
 * STEP 2: Validate SMS code and get tokenTemporal
 */
class ValidateRecoverySmsUseCase(
    private val repository: PasswordRecoveryRepository
) {
    /**
     * @return Result.Success(tokenTemporal) - must be stored for step 3
     */
    suspend operator fun invoke(dni: String, codigo: String): Result<String> {
        return repository.validateSmsCode(dni, codigo)
    }
}

/**
 * STEP 3: Change password using tokenTemporal
 */
class ChangePasswordUseCase(
    private val repository: PasswordRecoveryRepository
) {
    /**
     * @param tokenTemporal Token from step 2 (already includes "Bearer ")
     * @param newPassword New password to set
     */
    suspend operator fun invoke(tokenTemporal: String, newPassword: String): Result<Unit> {
        return repository.changePassword(tokenTemporal, newPassword)
    }
}
