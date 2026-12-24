package com.fortuna.network.api

import com.fortuna.network.dto.ApiResponse
import com.fortuna.network.dto.Points.PointsEvaluateDataDto
import com.fortuna.network.dto.Points.PointsGuaranteeDataDto
import com.fortuna.network.dto.Points.PointsOperationRequestDto
import com.fortuna.network.dto.Points.PointsRechargeDataDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface PointsApi {

    @GET("puntos/recargar/{idUsuario}/{puntos}")
    suspend fun rechargePoints(
        @Path("idUsuario") idUsuario: Int,
        @Path("puntos") puntos: Int
    ): ApiResponse<PointsRechargeDataDto>

    @POST("puntos/evaluar")
    suspend fun evaluate(
        @Body request: PointsOperationRequestDto
    ): ApiResponse<PointsEvaluateDataDto>

    @POST("puntos/garantizar")
    suspend fun guarantee(
        @Body request: PointsOperationRequestDto
    ): ApiResponse<PointsGuaranteeDataDto>
}