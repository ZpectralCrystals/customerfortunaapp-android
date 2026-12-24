package com.fortuna.network.dto.Dashboard

import com.google.gson.annotations.SerializedName

data class PrestamoCalificaDto(
    @SerializedName("califica") val califica: String?,
    @SerializedName("nroPrestamos") val nroPrestamos: Int?
)