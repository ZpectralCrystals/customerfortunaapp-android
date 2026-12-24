package com.fortuna.data.repository

import com.fortuna.domain.model.IdentiaProcessResult
import com.fortuna.domain.model.IdentiaTokenResult
import com.fortuna.domain.repository.CatalogRepository
import com.fortuna.domain.util.Result
import com.fortuna.network.api.CatalogApi
import com.fortuna.network.api.IdentiaApi
import com.fortuna.network.dto.catalog.GuardarSelfieRequestDto
import com.fortuna.network.util.TokenStore
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class CatalogRepositoryImpl @Inject constructor(
    private val api: CatalogApi,
    private val identiaApi: IdentiaApi,
    private val tokenStore: TokenStore
) : CatalogRepository {

    private suspend fun createIdentiaProcessInternal(
        docId: String,
        nat: String,
        description: String,
        challenges: String
    ): Result<IdentiaProcessResult> {
        val token = tokenStore.getIdentiaToken().orEmpty()
        if (token.isBlank()) {
            return Result.Error("Token de biometria vacio")
        }

        val response = identiaApi.createIdProcess(
            authorization = "jwt-bearer $token",
            docCountry = "PER",
            docType = "DNI",
            docId = docId,
            nat = nat,
            description = description,
            challenges = challenges
        )

        val idSession = response.id.orEmpty()
        if (idSession.isBlank()) {
            return Result.Error(response.message ?: "No se pudo crear la sesion de biometria")
        }

        return Result.Success(
            IdentiaProcessResult(
                id = idSession,
                idSession = idSession
            )
        )
    }

    private suspend fun createIdentiaProcessWithNatInternal(
        docId: String,
        nat: String,
        description: String,
        challenges: String
    ): Result<IdentiaProcessResult> {
        val token = tokenStore.getIdentiaToken().orEmpty()
        if (token.isBlank()) {
            return Result.Error("Token de biometria vacio")
        }

        val response = identiaApi.createIdProcessWithNat(
            authorization = "jwt-bearer $token",
            docId = docId,
            nat = nat,
            description = description,
            challenges = challenges
        )

        val idSession = response.id.orEmpty()
        if (idSession.isBlank()) {
            return Result.Error(response.message ?: "No se pudo crear la sesion de selfie")
        }

        return Result.Success(
            IdentiaProcessResult(
                id = idSession,
                idSession = idSession
            )
        )
    }

    private fun Throwable.toIdentiaMessage(defaultMessage: String): String {
        return when (this) {
            is HttpException -> {
                val backendMessage = try {
                    response()?.errorBody()?.string()?.trim().orEmpty()
                } catch (_: IOException) {
                    ""
                }

                when {
                    backendMessage.contains("per_id not found", ignoreCase = true) -> {
                        "HTTP ${code()}\nNo existe un rostro enrolado en Identia para este documento."
                    }
                    backendMessage.isNotBlank() -> "HTTP ${code()}\n$backendMessage"
                    else -> "HTTP ${code()}"
                }
            }
            else -> message ?: defaultMessage
        }
    }

    override suspend fun getDepartamentos(): List<String> {
        val response = api.getUbigeo("-", "-")
        return response.data ?: emptyList()
    }

    override suspend fun getProvincias(departamento: String): List<String> {
        val response = api.getUbigeo(departamento, "-")
        return response.data ?: emptyList()
    }

    override suspend fun getDistritos(departamento: String, provincia: String): List<String> {
        val response = api.getUbigeo(departamento, provincia)
        return response.data ?: emptyList()
    }

    override suspend fun getTokenIdentia(): Result<IdentiaTokenResult> {
        return try {
            val response = api.getTokenIdentia()
            if (response.code != "0") {
                return Result.Error(response.message ?: "Error al obtener token de biometria")
            }

            val data = response.data
                ?: return Result.Error(response.message ?: "Token de biometria vacio")

            val token = data.accessToken.orEmpty()
            if (token.isBlank()) {
                return Result.Error("Token de biometria vacio")
            }

            tokenStore.setIdentiaToken(token)

            Result.Success(
                IdentiaTokenResult(
                    accessToken = token,
                    clientName = data.clientName.orEmpty()
                )
            )
        } catch (e: Exception) {
            Result.Error(e.message ?: "Error inesperado al obtener token de biometria")
        }
    }

    override suspend fun createIdentiaProcess(docId: String): Result<IdentiaProcessResult> {
        return try {
            createIdentiaProcessInternal(
                docId = docId,
                nat = "PER",
                description = "Fortuna biometria",
                challenges = "[\"match:ocr:id\",\"liveness:selfie\",\"match:portrait:selfie\",\"register:face\"]"
            )
        } catch (e: Exception) {
            Result.Error(e.message ?: "Error inesperado al crear la sesion de biometria")
        }
    }

    override suspend fun createIdentiaSelfieProcess(docId: String): Result<IdentiaProcessResult> {
        return try {
            createIdentiaProcessWithNatInternal(
                docId = docId,
                nat = "PER",
                description = "Fortuna firma selfie",
                challenges = "[\"liveness:selfie\",\"match:db:selfie\"]"
            )
        } catch (e: Exception) {
            Result.Error(e.toIdentiaMessage("Error inesperado al crear la sesion de selfie"))
        }
    }

    override suspend fun firmarPdfIdentia(id: String): Result<Unit> {
        return try {
            val response = api.firmarPdfIdentia(id)
            if (response.code == "0") {
                Result.Success(Unit)
            } else {
                Result.Error(response.message ?: "Error al firmar PDF con Identia")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Error inesperado al firmar PDF con Identia")
        }
    }

    override suspend fun guardarSelfie(idUsuario: Int, imagen: String): Result<Unit> {
        return try {
            val response = api.guardarSelfie(
                GuardarSelfieRequestDto(
                    idUsuario = idUsuario,
                    imagen = imagen
                )
            )

            if (response.code == "0" && response.data?.codigo == "OK") {
                Result.Success(Unit)
            } else {
                Result.Error(response.data?.mensaje ?: response.message ?: "Error al guardar selfie")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Error inesperado al guardar selfie")
        }
    }
}
