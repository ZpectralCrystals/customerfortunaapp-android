package com.fortuna.network.api

import com.fortuna.network.dto.ApiResponse
import com.fortuna.network.dto.Dashboard.DashboardDataDto
import com.fortuna.network.dto.Dashboard.EmpresaDatosDto
import com.fortuna.network.dto.Dashboard.PrestamoCalificaDto
import com.fortuna.network.dto.Dashboard.PrestamoEvaluacionDto
import com.fortuna.network.dto.Dashboard.PrestamoEvaluarRequestDto
import com.fortuna.network.dto.Dashboard.PrestamoRegistroDto
import com.fortuna.network.dto.Dashboard.PrestamoRegistroRequestDto
import com.fortuna.network.dto.Dashboard.PrestamoValidacionDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface DashboardApi {
    @GET("dashboard/prestamo/{userId}")
    suspend fun getDashboard(
        @Path("userId") userId: String
    ): ApiResponse<DashboardDataDto>

    @GET("empresa/datos/{ruc}")
    suspend fun getEmpresaDatos(
        @Path("ruc") ruc: String
    ): ApiResponse<EmpresaDatosDto>

    @GET("prestamo/califica/{dni}")
    suspend fun getPrestamoCalifica(
        @Path("dni") dni: String
    ): ApiResponse<PrestamoCalificaDto>

    @GET("prestamo/validacion/{dni}")
    suspend fun getPrestamoValidacion(
        @Path("dni") dni: String
    ): ApiResponse<PrestamoValidacionDto>

    @POST("prestamo/evaluar")
    suspend fun evaluarPrestamo(
        @Body request: PrestamoEvaluarRequestDto
    ): ApiResponse<PrestamoEvaluacionDto>

    @POST("prestamo/registro")
    suspend fun registrarPrestamo(
        @Body request: PrestamoRegistroRequestDto
    ): ApiResponse<PrestamoRegistroDto>

}
