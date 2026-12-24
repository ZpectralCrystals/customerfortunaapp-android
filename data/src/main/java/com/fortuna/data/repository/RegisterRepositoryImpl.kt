package com.fortuna.data.repository

import android.util.Log
import com.fortuna.data.mapper.toDomain
import com.fortuna.data.mapper.toDto
import com.fortuna.domain.model.RegisterUserRequest
import com.fortuna.domain.model.RegisterUserResult
import com.fortuna.domain.model.UserDniData
import com.fortuna.domain.repository.RegisterRepository
import com.fortuna.network.api.RegisterApi
import javax.inject.Inject
import com.fortuna.domain.util.Result
import com.fortuna.network.dto.ApiResponse
import com.fortuna.network.dto.register.RegisterUserRequestDto

class RegisterRepositoryImpl @Inject constructor(
    private val registerApi: RegisterApi
) : RegisterRepository {

    override suspend fun sendRecoverySms(dni: String, phone: String): Boolean {
        return try {
            val response = registerApi.solicitarCodigoSms(dni, phone)
            Log.d("REGISTER_REPO", "Response: $response")

            response.code == "0"
        } catch (e: Exception) {
            Log.e("REGISTER_REPO", "Error sendRecoverySms", e)
            false
        }
    }
    override suspend fun validateSmsCode(dni: String, code: String): Boolean {
        return try {
            val response = registerApi.validarCodigoSms(dni, code)
            Log.d("REGISTER_REPO", "validateSmsCode response: $response")

            response.code == "0" && response.data?.codigo == "0"
        } catch (e: Exception) {
            Log.e("REGISTER_REPO", "Error validateSmsCode", e)
            false
        }
    }

    override suspend fun getUserDataByDni(dni: String): Result<UserDniData> {
        return try {
            val response = registerApi.getUserDataByDni(dni)
            Log.d("REGISTER_REPO", "getUserDataByDni response: $response")

            if (response.code != "0") {
                return Result.Error(response.message ?: "Backend error")
            }

            val data = response.data
            if (data == null) {
                return Result.Error("No se encontraron datos del usuario")
            }

            Result.Success(data.toDomain())

        } catch (e: retrofit2.HttpException) {
            Log.e("REGISTER_REPO", "HTTP error", e)
            Result.Error("Error servidor ${e.code()}")

        } catch (e: java.net.UnknownHostException) {
            Log.e("REGISTER_REPO", "No internet", e)
            Result.Error("Sin conexión a internet")

        } catch (e: Exception) {
            Log.e("REGISTER_REPO", "Unknown error", e)
            Result.Error("Error inesperado")
        }
    }

    override suspend fun registerUser(
        request: RegisterUserRequest
    ): Result<RegisterUserResult> {

        return try {
            val response = registerApi.registerUser(request.toDto())
            Log.d("REGISTER_REPO", "registerUser response: $response")

            // 🚨 1. REGLA NUEVA: Validar si el backend ocultó un error dentro de "data"
            val innerCode = response.data?.codigo
            if (innerCode == "ERROR_VALIDACION" || (innerCode != null && innerCode != "0" && innerCode != "OK" && innerCode != "00")) {
                val realMessage = response.data?.mensaje ?: "Ocurrió un error de validación"
                Log.e("REGISTER_REPO", "Error de negocio interceptado: $realMessage")
                return Result.Error(realMessage)
            }

            // 2. Validación estándar del root
            if (response.code != "0") {
                return Result.Error(response.message ?: "Error backend")
            }

            // 3. Flujo exitoso real
            val result = RegisterUserResult(
                code = response.code ?: "-1",
                message = response.message ?: "Sin mensaje",
                data = response.data
            )

            Result.Success(result)

        } catch (e: retrofit2.HttpException) {
            Log.e("REGISTER_REPO", "HTTP error", e)
            Result.Error("Error servidor ${e.code()}")

        } catch (e: java.net.UnknownHostException) {
            Log.e("REGISTER_REPO", "No internet", e)
            Result.Error("Sin conexión a internet")

        } catch (e: Exception) {
            Log.e("REGISTER_REPO", "Unknown error", e)
            Result.Error("Error inesperado")
        }
    }

}