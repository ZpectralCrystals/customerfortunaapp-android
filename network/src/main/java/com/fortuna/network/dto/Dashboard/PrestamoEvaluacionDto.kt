package com.fortuna.network.dto.Dashboard

import com.google.gson.annotations.SerializedName

data class PrestamoEvaluacionDto(
    @SerializedName("cuotaMensual") val cuotaMensual: String?,
    @SerializedName("tea") val tea: String?,
    @SerializedName("tcea") val tcea: String?,
    @SerializedName("comisionCredito") val comisionCredito: String?,
    @SerializedName("comision") val comision: String?,
    @SerializedName("totalPagar") val totalPagar: String?,
    @SerializedName("montoDesembolsar") val montoDesembolsar: String?,
    @SerializedName("fechaPago") val fechaPago: String?
)
