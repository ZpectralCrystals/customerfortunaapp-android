
package com.fortuna.network.api

import com.fortuna.network.dto.ApiResponse
import com.fortuna.network.dto.LoginResponseDto
import com.fortuna.network.dto.auth.ResetPasswordResponseDto
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface AuthApi {
    @FormUrlEncoded
    @POST("login")
    suspend fun login(
        @Field("usuario") usuario: String,
        @Field("password") password: String
    ): LoginResponseDto

    @FormUrlEncoded
    @POST("refresh")
    suspend fun refresh(
        @Field("usuario") usuario: String
    ): LoginResponseDto

    @FormUrlEncoded
    @POST("reset_password")
    suspend fun resetPassword(
        @Field("dni") dni: String,
        @Field("token") resetToken: String,
        @Field("password") password: String
    ): ResetPasswordResponseDto

    @FormUrlEncoded
    @POST("validate_otp")
    suspend fun validateOtp(
        @Field("dni") dni: String,
        @Field("code") code: String
    ): ApiResponse<String?>
}
