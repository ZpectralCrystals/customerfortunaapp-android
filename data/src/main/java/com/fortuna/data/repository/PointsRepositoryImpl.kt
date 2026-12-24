package com.fortuna.data.repository

import com.fortuna.data.mapper.toDomain
import com.fortuna.data.mapper.toDto
import com.fortuna.domain.model.PointsEvaluateResult
import com.fortuna.domain.model.PointsGuaranteeResult
import com.fortuna.domain.model.PointsOperationRequest
import com.fortuna.domain.model.PointsRechargeResult
import com.fortuna.domain.repository.PointsRepository
import com.fortuna.network.api.PointsApi
import com.fortuna.network.dto.ApiResponse
import javax.inject.Inject
import com.fortuna.domain.util.Result
import org.json.JSONObject
import retrofit2.HttpException

class PointsRepositoryImpl @Inject constructor(
    private val api: PointsApi
) : PointsRepository {

    override suspend fun rechargePoints(
        idUsuario: Int,
        puntos: Int
    ): Result<PointsRechargeResult> = safeApiCall(
        call = { api.rechargePoints(idUsuario, puntos) },
        mapper = { it.toDomain() }
    )

    override suspend fun evaluate(
        request: PointsOperationRequest
    ): Result<PointsEvaluateResult> = safeApiCall(
        call = { api.evaluate(request.toDto()) },
        mapper = { it.toDomain() }
    )

    override suspend fun guarantee(
        request: PointsOperationRequest
    ): Result<PointsGuaranteeResult> = safeApiCall(
        call = { api.guarantee(request.toDto()) },
        mapper = { it.toDomain() }
    )

    private suspend fun <TDto, TDomain> safeApiCall(
        call: suspend () -> ApiResponse<TDto>,
        mapper: (TDto) -> TDomain
    ): Result<TDomain> {
        return try {
            val response = call()
            if (response.code != "0") {
                return Result.Error(message = response.message ?: "Error del servidor")
            }

            val data = response.data
                ?: return Result.Error(message = response.message ?: "Respuesta vacía del servidor")

            Result.Success(mapper(data))
        } catch (e: HttpException) {
            val backendMessage = e.response()
                ?.errorBody()
                ?.string()
                ?.let(::extractBackendMessage)

            Result.Error(
                message = backendMessage ?: "Error servidor ${e.code()}"
            )
        } catch (e: Exception) {
            Result.Error(message = e.message ?: "Error inesperado")
        }
    }

    private fun extractBackendMessage(rawBody: String): String? {
        return runCatching {
            JSONObject(rawBody).optString("message").takeIf { it.isNotBlank() }
        }.getOrNull()
    }
}
