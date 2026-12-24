package com.fortuna.domain.model.DashBoard

data class Dashboard(
    val puntosDisponibles: Double,
    val puntosGarantia: Double,
    val puntosActivar: Double,
    val prestamoEstado: String?,
    val prestamoVencimiento: String?,
    val tienePrestamo: Boolean,
    val validado: Boolean,
    val prestamo: Prestamo?
)

data class Prestamo(
    val capitalPorPagar: Double,
    val capitalPagado: Double,
    val cuotasPagadas: Int,
    val montoInicial: Double,
    val plazoCuotas: Int,
    val montoSgtePago: Double,
    val vencimientoSgtePago: String?,
    val montoPrestamo: Double,
    val montoLiquidar: Double,
    val deudaTotalAtrasada: Double,
    val tea: String?,
    val tcea: String?
)
