package com.fortuna.domain.model.DashBoard

data class PrestamoEvaluarRequest(
    val idUsuario: Int,
    val monto: Int,
    val cuotas: Int
)