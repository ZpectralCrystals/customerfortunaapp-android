package com.fortuna.network.dto.Dashboard

import com.google.gson.annotations.SerializedName

data class PrestamoValidacionDto(
    @SerializedName("habilitado") val habilitado: String?,
    @SerializedName("descripcion") val descripcion: String?
)
