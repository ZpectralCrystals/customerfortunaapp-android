package com.fortuna.network.dto.catalog

import com.google.gson.annotations.SerializedName

data class GuardarSelfieRequestDto(
    @SerializedName("idUsuario") val idUsuario: Int,
    @SerializedName("imagen") val imagen: String
)

data class GuardarSelfieResponseDto(
    @SerializedName("codigo") val codigo: String?,
    @SerializedName("mensaje") val mensaje: String?
)
