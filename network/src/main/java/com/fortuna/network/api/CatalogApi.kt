package com.fortuna.network.api

import com.fortuna.network.dto.ApiResponse
import com.fortuna.network.dto.catalog.GuardarSelfieRequestDto
import com.fortuna.network.dto.catalog.GuardarSelfieResponseDto
import com.fortuna.network.dto.catalog.IdentiaTokenResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface CatalogApi {
    @GET("usuario/ubigeo/{departamento}/{provincia}")
    suspend fun getUbigeo(
        @Path("departamento") departamento: String,
        @Path("provincia") provincia: String
    ): ApiResponse<List<String>>

    @GET("biometria/login")
    suspend fun getTokenIdentia(): IdentiaTokenResponseDto

    @GET("firmar/pdf/{id}")
    suspend fun firmarPdfIdentia(
        @Path("id") id: String
    ): ApiResponse<Any>

    @POST("biometria/selfie")
    suspend fun guardarSelfie(
        @Body request: GuardarSelfieRequestDto
    ): ApiResponse<GuardarSelfieResponseDto>
}
