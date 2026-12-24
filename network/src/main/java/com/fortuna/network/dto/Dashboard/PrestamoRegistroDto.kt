package com.fortuna.network.dto.Dashboard

import com.google.gson.annotations.SerializedName

data class PrestamoRegistroDto(
    @SerializedName("codigo") val codigo: String?,
    @SerializedName("mensaje") val mensaje: String?
)