package com.fortuna.network.api

import com.fortuna.network.dto.ApiResponse
import com.fortuna.network.dto.register.RegisterUserRequestDto
import com.fortuna.network.dto.register.RegisterUserResponseDto
import com.fortuna.network.dto.register.SmsCodeResponseDto
import com.fortuna.network.dto.register.UbigeoResponseDto
import com.fortuna.network.dto.register.UserDataDniResponseDto
import com.fortuna.network.dto.register.ValidateSmsResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface RegisterApi {

    @GET("usuario/solicitar-codigo-sms/{dni}/{celular}")
    suspend fun solicitarCodigoSms(
        @Path("dni") dni: String,
        @Path("celular") celular: String
    ): SmsCodeResponseDto

    @GET("usuario/validar-codigo-sms/{dni}/{codigo}")
    suspend fun validarCodigoSms(
        @Path("dni") dni: String,
        @Path("codigo") codigo: String
    ): ValidateSmsResponseDto

    @GET("usuario/datos/{dni}")
    suspend fun getUserDataByDni(
        @Path("dni") dni: String
    ): UserDataDniResponseDto

    @POST("usuario/registro")
    suspend fun registerUser(
        @Body request: RegisterUserRequestDto
    ): RegisterUserResponseDto

}