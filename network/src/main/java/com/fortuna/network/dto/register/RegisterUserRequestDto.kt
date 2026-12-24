package com.fortuna.network.dto.register

data class RegisterUserRequestDto(
    val dni: String,
    val nombres: String,
    val apellidos: String,
    val empresa: String,
    val ingresoMensual: Int,
    val ocupacion: String,
    val estadoCivil: String,
    val gradoInstruccion: String,
    val diaCuota: Int,
    val celular: String,
    val correo: String,
    val comoConociste: String,
    val departamento: String,
    val provincia: String,
    val distrito: String,
    val domicilio: String,
    val password: String
)