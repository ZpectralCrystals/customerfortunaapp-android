package com.fortuna.data.repository

import com.fortuna.domain.repository.UserRepository
import com.fortuna.network.api.UserApiService
import com.fortuna.network.dto.UserResponseDTO
import com.google.gson.Gson
import java.net.UnknownHostException
import javax.inject.Inject
import retrofit2.HttpException

class UserRepositoryImpl @Inject constructor(
    private val userApiService: UserApiService,
    private val gson: Gson
) : UserRepository {

    override suspend fun deleteAccount(userId: String): Result<String> {
        return try {
            val response = userApiService.deleteAccount(userId)
            Result.success(response.message ?: "Respuesta sin mensaje")
        } catch (e: HttpException) {
            if (e.code() == 500) {
                val errorMessage = parseErrorMessage(e)
                return Result.failure(IllegalStateException(errorMessage))
            }

            Result.failure(IllegalStateException("Error del servidor: ${e.code()}"))
        } catch (e: UnknownHostException) {
            Result.failure(IllegalStateException("Sin conexión a internet"))
        } catch (e: Exception) {
            Result.failure(IllegalStateException("Error inesperado"))
        }
    }

    private fun parseErrorMessage(exception: HttpException): String {
        val body = exception.response()?.errorBody()?.string()
        if (body.isNullOrBlank()) {
            return "Error del servidor"
        }

        val parsed = runCatching {
            gson.fromJson(body, UserResponseDTO::class.java)
        }.getOrNull()

        return parsed?.message?.takeIf { it.isNotBlank() }
            ?: "Error del servidor"
    }
}
