package com.fortuna.domain.repository

import com.fortuna.domain.model.IdentiaProcessResult
import com.fortuna.domain.model.IdentiaTokenResult
import com.fortuna.domain.util.Result

interface CatalogRepository {
    suspend fun getDepartamentos(): List<String>
    suspend fun getProvincias(departamento: String): List<String>
    suspend fun getDistritos(departamento: String, provincia: String): List<String>
    suspend fun getTokenIdentia(): Result<IdentiaTokenResult>
    suspend fun createIdentiaProcess(docId: String): Result<IdentiaProcessResult>
    suspend fun createIdentiaSelfieProcess(docId: String): Result<IdentiaProcessResult>
    suspend fun firmarPdfIdentia(id: String): Result<Unit>
    suspend fun guardarSelfie(idUsuario: Int, imagen: String): Result<Unit>
}
