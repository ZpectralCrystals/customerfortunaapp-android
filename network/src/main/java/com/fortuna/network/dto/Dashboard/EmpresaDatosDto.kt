package com.fortuna.network.dto.Dashboard

import com.google.gson.annotations.SerializedName

data class EmpresaDatosDto(
    @SerializedName("ruc") val ruc: String?,
    @SerializedName("razonSocial") val razonSocial: String?
)