package com.fortuna.domain.repository

import com.fortuna.domain.model.DashBoard.Dashboard
import com.fortuna.domain.model.DashBoard.EmpresaDatosResult
import com.fortuna.domain.model.DashBoard.PrestamoCalificaResult
import com.fortuna.domain.model.DashBoard.PrestamoEvaluacionResult
import com.fortuna.domain.model.DashBoard.PrestamoEvaluarRequest
import com.fortuna.domain.model.DashBoard.PrestamoRegistroRequest
import com.fortuna.domain.model.DashBoard.PrestamoRegistroResult
import com.fortuna.domain.model.DashBoard.PrestamoValidacionResult
import com.fortuna.domain.util.Result
interface MainRepository {

    suspend fun getDashboard(userId: String): Result<Dashboard>
    suspend fun getEmpresaDatos(ruc: String): Result<EmpresaDatosResult>
    suspend fun getPrestamoCalifica(dni: String): Result<PrestamoCalificaResult>
    suspend fun getPrestamoValidacion(dni: String): Result<PrestamoValidacionResult>
    suspend fun evaluarPrestamo(request: PrestamoEvaluarRequest): Result<PrestamoEvaluacionResult>
    suspend fun registrarPrestamo(request: PrestamoRegistroRequest): Result<PrestamoRegistroResult>
}
