
package com.fortuna.data.datasource

import com.fortuna.network.api.AuthApi
import com.fortuna.network.dto.ApiResponse
import com.fortuna.network.dto.LoginResponseDto
import com.fortuna.network.util.TokenStore
import javax.inject.Inject

class AuthRemoteDataSource @Inject constructor(
    private val authApi: AuthApi,
    private val tokenStore: TokenStore
) {

    suspend fun login(usuario: String, password: String): LoginResponseDto {
        val response = authApi.login(usuario, password)
        persistSession(response)
        return response
    }

    suspend fun refresh(usuario: String): LoginResponseDto {
        val response = authApi.refresh(usuario)
        persistSession(response)
        return response
    }

    suspend fun validateOtp(dni: String, code: String): ApiResponse<String?> {
        return authApi.validateOtp(dni, code)
    }

    suspend fun resetPassword(dni: String, resetToken: String, newPassword: String) = 
        authApi.resetPassword(dni, resetToken, newPassword)

    suspend fun clearToken() {
        tokenStore.clear()
    }

    private suspend fun persistSession(response: LoginResponseDto) {
        val data = response.data
        val token = data?.token

        if (response.code == "0" && !token.isNullOrBlank()) {
            tokenStore.setToken(token)
            tokenStore.setUserId(data.idUsuario)
            tokenStore.setUserName(data.nombreCompleto)
            tokenStore.setUserEmail(data.correo)
            tokenStore.setUserPhone(data.celular)
        }
    }
}
