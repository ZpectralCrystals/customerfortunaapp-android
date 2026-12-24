package com.fortuna.domain.repository

import com.fortuna.domain.util.Result

/**
 * Repository interface for the 3-step password recovery flow.
 * 
 * Flow:
 * 1. requestSmsCode(dni, celular) -> Sends SMS
 * 2. validateSmsCode(dni, codigo) -> Returns tokenTemporal
 * 3. changePassword(tokenTemporal, newPassword) -> Changes password
 */
interface PasswordRecoveryRepository {

    /**
     * STEP 1: Request SMS code
     * 
     * @param dni User's DNI
     * @param celular User's phone number
     * @return Result.Success(Unit) on success, Result.Error on failure
     */
    suspend fun requestSmsCode(dni: String, celular: String): Result<Unit>

    /**
     * STEP 2: Validate SMS code
     * 
     * @param dni User's DNI
     * @param codigo OTP code received via SMS
     * @return Result.Success(tokenTemporal) on success - token is needed for step 3
     */
    suspend fun validateSmsCode(dni: String, codigo: String): Result<String>

    /**
     * STEP 3: Change password
     * 
     * @param tokenTemporal Token received from step 2 (already includes "Bearer ")
     * @param newPassword The new password
     * @return Result.Success(Unit) on success
     */
    suspend fun changePassword(tokenTemporal: String, newPassword: String): Result<Unit>
}
