package com.fortuna.network.dto.Points

data class PointsOperationRequestDto(
    val idUsuario: Int,
    val puntos: Int,
    val cuotas: Int,
    val diaPago: Int
)
