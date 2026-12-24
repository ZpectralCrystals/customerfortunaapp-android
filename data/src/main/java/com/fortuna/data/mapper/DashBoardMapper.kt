package com.fortuna.data.mapper

import com.fortuna.domain.model.DashBoard.Dashboard
import com.fortuna.domain.model.DashBoard.EmpresaDatosResult
import com.fortuna.domain.model.DashBoard.Prestamo
import com.fortuna.domain.model.DashBoard.PrestamoCalificaResult
import com.fortuna.domain.model.DashBoard.PrestamoEvaluacionResult
import com.fortuna.domain.model.DashBoard.PrestamoEvaluarRequest
import com.fortuna.domain.model.DashBoard.PrestamoRegistroRequest
import com.fortuna.domain.model.DashBoard.PrestamoRegistroResult
import com.fortuna.domain.model.DashBoard.PrestamoValidacionResult
import com.fortuna.network.dto.Dashboard.DashboardDataDto
import com.fortuna.network.dto.Dashboard.EmpresaDatosDto
import com.fortuna.network.dto.Dashboard.PrestamoCalificaDto
import com.fortuna.network.dto.Dashboard.PrestamoDto
import com.fortuna.network.dto.Dashboard.PrestamoEvaluacionDto
import com.fortuna.network.dto.Dashboard.PrestamoEvaluarRequestDto
import com.fortuna.network.dto.Dashboard.PrestamoRegistroDto
import com.fortuna.network.dto.Dashboard.PrestamoRegistroRequestDto
import com.fortuna.network.dto.Dashboard.PrestamoValidacionDto

private fun String?.toDoubleSafe(): Double = this?.toDoubleOrNull() ?: 0.0
private fun String?.toIntSafe(): Int = this?.toIntOrNull() ?: 0
private fun String?.toBool01(): Boolean = this == "1"

fun DashboardDataDto.toDomain(): Dashboard {
    return Dashboard(
        puntosDisponibles = puntosDisponibles.toDoubleSafe(),
        puntosGarantia = puntosGarantia.toDoubleSafe(),
        puntosActivar = puntosActivar.toDoubleSafe(),
        prestamoEstado = prestamoEstado,
        prestamoVencimiento = prestamoVencimiento,
        tienePrestamo = tienePrestamo.toBool01(),
        validado = validado.toBool01(),
        prestamo = prestamo?.toDomain()
    )
}

fun PrestamoDto.toDomain(): Prestamo {
    return Prestamo(
        capitalPorPagar = capitalPorPagar.toDoubleSafe(),
        capitalPagado = capitalPagado.toDoubleSafe(),
        cuotasPagadas = cuotasPagadas.toIntSafe(),
        montoInicial = montoInicial.toDoubleSafe(),
        plazoCuotas = plazoCuotas.toIntSafe(),
        montoSgtePago = montoSgtePago.toDoubleSafe(),
        vencimientoSgtePago = vencimientoSgtePago,
        montoPrestamo = montoPrestamo.toDoubleSafe(),
        montoLiquidar = montoLiquidar.toDoubleSafe(),
        deudaTotalAtrasada = deudaTotalAtrasada.toDoubleSafe(),
        tea = tea,
        tcea = tcea
    )
}

fun EmpresaDatosDto.toDomain(): EmpresaDatosResult {
    return EmpresaDatosResult(
        ruc = ruc.orEmpty(),
        razonSocial = razonSocial.orEmpty()
    )
}

fun PrestamoCalificaDto.toDomain(): PrestamoCalificaResult {
    return PrestamoCalificaResult(
        califica = califica.orEmpty(),
        nroPrestamos = nroPrestamos ?: 0
    )
}

fun PrestamoValidacionDto.toDomain(): PrestamoValidacionResult {
    return PrestamoValidacionResult(
        habilitado = habilitado.orEmpty(),
        descripcion = descripcion.orEmpty()
    )
}

fun PrestamoEvaluarRequest.toDto(): PrestamoEvaluarRequestDto {
    return PrestamoEvaluarRequestDto(
        idUsuario = idUsuario,
        monto = monto,
        cuotas = cuotas
    )
}
fun PrestamoEvaluacionDto.toDomain(): PrestamoEvaluacionResult {
    return PrestamoEvaluacionResult(
        cuotaMensual = cuotaMensual.orEmpty(),
        tea = tea.orEmpty(),
        tcea = tcea.orEmpty(),
        comisionCredito = comisionCredito.orEmpty(),
        comision = comision.orEmpty(),
        totalPagar = totalPagar.orEmpty(),
        montoDesembolsar = montoDesembolsar.orEmpty(),
        fechaPago = fechaPago.orEmpty()
    )
}

fun PrestamoRegistroRequest.toDto(): PrestamoRegistroRequestDto {
    return PrestamoRegistroRequestDto(
        idUsuario = idUsuario,
        monto = monto,
        cuotas = cuotas,

        // ✅ Datos Laborales agregados
        rucEmpleador = rucEmpleador,
        razonSocialEmpleador = razonSocialEmpleador,
        sueldoMensual = sueldoMensual,
        otrosIngresos = otrosIngresos,
        cargo = cargo,
        regimenPensionario = regimenPensionario,
        rubro = rubro,
        fechaIngreso = fechaIngreso,

        // ✅ Ubicación
        departamento = departamento,
        provincia = provincia,
        distrito = distrito,
        domicilio = domicilio,

        // ✅ Datos bancarios
        titular = titular,
        banco = banco,
        otroBanco = otroBanco,
        cuenta = cuenta,
        cci = cci
    )
}

fun PrestamoRegistroDto.toDomain(): PrestamoRegistroResult {
    return PrestamoRegistroResult(
        codigo = codigo.orEmpty(),
        mensaje = mensaje.orEmpty()
    )
}
