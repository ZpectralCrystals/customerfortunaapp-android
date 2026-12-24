package com.fortuna.data.repository

import com.fortuna.data.datasource.AuthRemoteDataSource
import com.fortuna.domain.model.AuthResult
import com.fortuna.domain.repository.AuthRepository
import com.fortuna.domain.util.Result
import kotlinx.coroutines.delay
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource
) : AuthRepository {

    override suspend fun isDniRegistered(dni: String): Boolean {
        val last = dni.lastOrNull()?.digitToIntOrNull() ?: return false
        return last % 2 == 0
    }

    override suspend fun login(dni: String, password: String): AuthResult {
        return try {
            val response = authRemoteDataSource.login(
                usuario = dni,
                password = password
            )

            val userId = response.data?.idUsuario

            if (response.code == "0" && userId != null) {
                AuthResult.Success(userId = userId)
            } else {
                AuthResult.Error(message = response.message ?: "Error de autenticación")
            }
        } catch (e: Exception) {
            AuthResult.Error(message = "Error de red: ${e.message}")
        }
    }

    override suspend fun refreshSession(dni: String): AuthResult {
        return try {
            val response = authRemoteDataSource.refresh(usuario = dni)
            val userId = response.data?.idUsuario

            if (response.code == "0" && userId != null) {
                AuthResult.Success(userId = userId)
            } else {
                AuthResult.Error(message = response.message ?: "Error al refrescar la sesión")
            }
        } catch (e: Exception) {
            AuthResult.Error(message = "Error de red: ${e.message}")
        }
    }

    override suspend fun register(
        dni: String,
        email: String,
        phone: String,
        password: String
    ): AuthResult {
        // Si tu register real está en otro repo (RegisterRepository), déjalo así o implementa acá.
        delay(1500)
        return AuthResult.Success(userId = dni)
    }

    override suspend fun resetPassword(
        dni: String,
        resetToken: String,
        newPassword: String
    ): Result<Unit> {
        return try {
            val response = authRemoteDataSource.resetPassword(dni, resetToken, newPassword)
            if (response.code == "0") {
                Result.Success(Unit)
            } else {
                Result.Error(response.message ?: "Error al restablecer la contraseña")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.message}")
        }
    }

    override suspend fun validateRecoveryOtp(dni: String, code: String): Result<String> {
        return try {
            val response = authRemoteDataSource.validateOtp(dni, code)
            val token = response.data
            if (response.code == "0" && token != null) {
                Result.Success(token)
            } else {
                Result.Error(response.message ?: "Código de verificación inválido")
            }
        } catch (e: Exception) {
            Result.Error("Error de red: ${e.message}")
        }
    }
}
