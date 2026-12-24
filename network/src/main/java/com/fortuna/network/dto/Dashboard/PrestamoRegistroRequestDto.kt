package com.fortuna.network.dto.Dashboard

import com.google.gson.annotations.SerializedName

data class PrestamoRegistroRequestDto(
    @SerializedName("idUsuario") val idUsuario: Int,
    @SerializedName("monto") val monto: Int,
    @SerializedName("cuotas") val cuotas: Int,

    // ✅ Datos Laborales obligatorios (para que no falle tu Mapper)
    @SerializedName("rucEmpleador") val rucEmpleador: String,
    @SerializedName("razonSocialEmpleador") val razonSocialEmpleador: String,
    @SerializedName("sueldoMensual") val sueldoMensual: Double,
    @SerializedName("otrosIngresos") val otrosIngresos: Double,
    @SerializedName("cargo") val cargo: String,
    @SerializedName("regimenPensionario") val regimenPensionario: String,
    @SerializedName("rubro") val rubro: String,
    @SerializedName("fechaIngreso") val fechaIngreso: String,

    // Ubicación
    @SerializedName("departamento") val departamento: String,
    @SerializedName("provincia") val provincia: String,
    @SerializedName("distrito") val distrito: String,
    @SerializedName("domicilio") val domicilio: String,

    // Bancarios
    @SerializedName("titular") val titular: String,
    @SerializedName("banco") val banco: String,
    @SerializedName("otroBanco") val otroBanco: String,
    @SerializedName("cuenta") val cuenta: String,
    @SerializedName("cci") val cci: String
)

