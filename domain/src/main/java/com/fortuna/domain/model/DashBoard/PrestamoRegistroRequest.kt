package com.fortuna.domain.model.DashBoard


/**
 * Representa la solicitud completa para el registro de un nuevo préstamo.
 * Este modelo reside en la capa de Domain.
 */
data class PrestamoRegistroRequest(
    // Datos de Usuario y Préstamo
    val idUsuario: Int,
    val monto: Int,
    val cuotas: Int,

    // Datos Laborales
    val rucEmpleador: String,
    val razonSocialEmpleador: String,
    val sueldoMensual: Double,
    val otrosIngresos: Double,
    val cargo: String,
    val regimenPensionario: String,
    val rubro: String,
    val fechaIngreso: String, // Formato esperado: "dd-MM-yyyy"

    // Datos de Ubicación/Domicilio
    val departamento: String,
    val provincia: String,
    val distrito: String,
    val domicilio: String,

    // Datos Bancarios
    val titular: String,
    val banco: String,
    val otroBanco: String,
    val cuenta: String,
    val cci: String
)