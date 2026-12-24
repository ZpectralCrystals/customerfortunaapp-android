package com.fortuna.network.dto.Dashboard

data class DashboardDataDto(
    val puntosDisponibles: String?,
    val puntosGarantia: String?,
    val puntosActivar: String?,
    val prestamoEstado: String?,
    val prestamoVencimiento: String?,
    val tienePrestamo: String?,
    val validado: String?,
    val prestamo: PrestamoDto?
)

data class PrestamoDto(
    val capitalPorPagar: String?,
    val capitalPagado: String?,
    val cuotasPagadas: String?,
    val montoInicial: String?,
    val plazoCuotas: String?,
    val montoSgtePago: String?,
    val vencimientoSgtePago: String?,
    val montoPrestamo: String?,
    val montoLiquidar: String?,
    val deudaTotalAtrasada: String?,
    val tea: String?,
    val tcea: String?
)
