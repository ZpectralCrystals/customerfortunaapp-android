package com.fortuna.network.dto.catalog

import com.fortuna.network.dto.ApiResponse
import com.google.gson.annotations.SerializedName

data class IdentiaTokenDataDto(
    @SerializedName("access_token") val accessToken: String?,
    @SerializedName("client_name") val clientName: String?
)

typealias IdentiaTokenResponseDto = ApiResponse<IdentiaTokenDataDto>
