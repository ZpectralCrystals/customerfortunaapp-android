package com.fortuna.domain.model

data class PointsRechargeResult(
    val puntosConfirmados: String,
    val nroMovimiento: String,
    val fecha: String
)

data class PointsEvaluateResult(
    val cuotaMensual: String,
    val tea: String,
    val tcea: String,
    val comisionCredito: String,
    val comision: String,
    val totalPagar: String,
    val montoDesembolsar: String
)

data class PointsGuaranteeResult(
    val garantizadaConfirmada: String
)

data class PointsOperationRequest(
    val idUsuario: Int,
    val puntos: Int,
    val cuotas: Int,
    val diaPago: Int
)