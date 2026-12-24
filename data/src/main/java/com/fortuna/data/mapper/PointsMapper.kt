package com.fortuna.data.mapper

import com.fortuna.domain.model.PointsEvaluateResult
import com.fortuna.domain.model.PointsGuaranteeResult
import com.fortuna.domain.model.PointsOperationRequest
import com.fortuna.domain.model.PointsRechargeResult
import com.fortuna.network.dto.Points.PointsEvaluateDataDto
import com.fortuna.network.dto.Points.PointsGuaranteeDataDto
import com.fortuna.network.dto.Points.PointsOperationRequestDto
import com.fortuna.network.dto.Points.PointsRechargeDataDto

fun PointsOperationRequest.toDto() = PointsOperationRequestDto(
    idUsuario = idUsuario,
    puntos = puntos,
    cuotas = cuotas,
    diaPago = diaPago
)

fun PointsRechargeDataDto.toDomain() = PointsRechargeResult(
    puntosConfirmados = puntosConfirmados.orEmpty(),
    nroMovimiento = nroMovimiento.orEmpty(),
    fecha = fecha.orEmpty()
)

fun PointsEvaluateDataDto.toDomain() = PointsEvaluateResult(
    cuotaMensual = cuotaMensual.orEmpty(),
    tea = tea.orEmpty(),
    tcea = tcea.orEmpty(),
    comisionCredito = comisionCredito.orEmpty(),
    comision = comision.orEmpty(),
    totalPagar = totalPagar.orEmpty(),
    montoDesembolsar = montoDesembolsar.orEmpty()
)

fun PointsGuaranteeDataDto.toDomain() = PointsGuaranteeResult(
    garantizadaConfirmada = garantizadaConfirmada.orEmpty()
)