package com.fortuna.network.api

import com.fortuna.network.dto.UserResponseDTO
import retrofit2.http.GET
import retrofit2.http.Path

interface UserApiService {

    @GET("usuario/eliminar/{idUsuario}")
    suspend fun deleteAccount(
        @Path("idUsuario") userId: String
    ): UserResponseDTO
}
