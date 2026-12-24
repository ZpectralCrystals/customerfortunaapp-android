package com.fortuna.network.dto.Dashboard

data class PrestamoEvaluarRequestDto(
    val idUsuario: Int,
    val monto: Int,
    val cuotas: Int
)