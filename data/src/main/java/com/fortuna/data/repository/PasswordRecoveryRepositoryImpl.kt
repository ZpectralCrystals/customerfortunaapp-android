package com.fortuna.data.repository

import android.util.Log
import com.fortuna.domain.repository.PasswordRecoveryRepository
import com.fortuna.domain.util.Result
import com.fortuna.network.api.PasswordRecoveryApi
import com.fortuna.network.dto.recovery.CambiarPasswordRequestDto
import com.fortuna.network.dto.recovery.SolicitarCodigoSmsRequestDto
import com.fortuna.network.dto.recovery.ValidarCodigoSmsRequestDto
import javax.inject.Inject

/**
 * Implementation of PasswordRecoveryRepository.
 * Handles the 3-step password recovery flow.
 */
class PasswordRecoveryRepositoryImpl @Inject constructor(
    private val api: PasswordRecoveryApi
) : PasswordRecoveryRepository {

    companion object {
        private const val TAG = "PASSWORD_RECOVERY_REPO"
    }

    /**
     * STEP 1: Request SMS code
     */
    override suspend fun requestSmsCode(dni: String, celular: String): Result<Unit> {
        return try {
            val request = SolicitarCodigoSmsRequestDto(dni = dni, celular = celular)
            Log.d(TAG, "Requesting SMS code for dni=$dni, celular=$celular")
            
            val response = api.solicitarCodigoSms(request)
            Log.d(TAG, "solicitarCodigoSms response: code=${response.code}, message=${response.message}")
            
            if (response.code == "0") {
                Result.Success(Unit)
            } else {
                Result.Error(response.message ?: "Error al enviar SMS")
            }
            
        } catch (e: retrofit2.HttpException) {
            Log.e(TAG, "HTTP error in requestSmsCode: ${e.code()}", e)
            Result.Error("Error del servidor: ${e.code()}")
            
        } catch (e: java.net.UnknownHostException) {
            Log.e(TAG, "No internet in requestSmsCode", e)
            Result.Error("Sin conexión a internet")
            
        } catch (e: Exception) {
            Log.e(TAG, "Unknown error in requestSmsCode", e)
            Result.Error("Error inesperado: ${e.message}")
        }
    }

    /**
     * STEP 2: Validate SMS code and extract tokenTemporal
     */
    override suspend fun validateSmsCode(dni: String, codigo: String): Result<String> {
        return try {
            val request = ValidarCodigoSmsRequestDto(dni = dni, codigo = codigo)
            Log.d(TAG, "Validating SMS code for dni=$dni")
            
            val response = api.validarCodigoSms(request)
            Log.d(TAG, "validarCodigoSms response: code=${response.code}, message=${response.message}")
            
            if (response.code != "0") {
                return Result.Error(response.message ?: "Código inválido")
            }
            
            // Extract tokenTemporal from response.data.token
            val tokenTemporal = response.data?.token
            if (tokenTemporal.isNullOrBlank()) {
                Log.e(TAG, "No token in response.data.token")
                return Result.Error("Token no recibido del servidor")
            }
            
            Log.d(TAG, "Token received: ${tokenTemporal.take(20)}...")
            Result.Success(tokenTemporal)
            
        } catch (e: retrofit2.HttpException) {
            Log.e(TAG, "HTTP error in validateSmsCode: ${e.code()}", e)
            Result.Error("Error del servidor: ${e.code()}")
            
        } catch (e: java.net.UnknownHostException) {
            Log.e(TAG, "No internet in validateSmsCode", e)
            Result.Error("Sin conexión a internet")
            
        } catch (e: Exception) {
            Log.e(TAG, "Unknown error in validateSmsCode", e)
            Result.Error("Error inesperado: ${e.message}")
        }
    }

    /**
     * STEP 3: Change password using tokenTemporal as Authorization header
     * 
     * IMPORTANT: The token is sent as-is. It already includes "Bearer " from backend.
     * Do NOT prepend another "Bearer " or you'll get "Bearer Bearer ..."
     */
    override suspend fun changePassword(tokenTemporal: String, newPassword: String): Result<Unit> {
        return try {
            val request = CambiarPasswordRequestDto(newPassword = newPassword)
            Log.d(TAG, "Changing password with Authorization header")
            
            // Send tokenTemporal directly as Authorization header
            // Backend returns it with "Bearer " already included
            val response = api.cambiarPassword(
                authorization = tokenTemporal,
                request = request
            )
            Log.d(TAG, "cambiarPassword response: code=${response.code}, message=${response.message}")
            
            if (response.code == "0") {
                Result.Success(Unit)
            } else {
                Result.Error(response.message ?: "Error al cambiar contraseña")
            }
            
        } catch (e: retrofit2.HttpException) {
            Log.e(TAG, "HTTP error in changePassword: ${e.code()}", e)
            Result.Error("Error del servidor: ${e.code()}")
            
        } catch (e: java.net.UnknownHostException) {
            Log.e(TAG, "No internet in changePassword", e)
            Result.Error("Sin conexión a internet")
            
        } catch (e: Exception) {
            Log.e(TAG, "Unknown error in changePassword", e)
            Result.Error("Error inesperado: ${e.message}")
        }
    }
}
