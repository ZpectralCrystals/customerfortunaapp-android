package com.fortuna.domain.repository

import com.fortuna.domain.model.AuthResult
import com.fortuna.domain.util.Result

interface AuthRepository {

    /**
     * Check if a DNI is already registered
     */
    suspend fun isDniRegistered(dni: String): Boolean

    /**
     * Login with DNI and password
     */
    suspend fun login(dni: String, password: String): AuthResult

    /**
     * Refresh current session with DNI
     */
    suspend fun refreshSession(dni: String): AuthResult

    /**
     * Register a new user
     */
    suspend fun register(
        dni: String,
        email: String,
        phone: String,
        password: String
    ): AuthResult

    /**
     * Reset the user's password
     */
    suspend fun resetPassword(
        dni: String,
        resetToken: String,
        newPassword: String
    ): Result<Unit>

    /**
     * Validate OTP for password recovery
     */
    suspend fun validateRecoveryOtp(dni: String, code: String): Result<String>
}
