package com.fortuna.domain.usecase.Main
import com.fortuna.domain.model.DashBoard.EmpresaDatosResult
import com.fortuna.domain.repository.MainRepository
import com.fortuna.domain.util.Result
class GetEmpresaDatosUseCase(
    private val repository: MainRepository
) {
    suspend operator fun invoke(ruc: String): Result<EmpresaDatosResult> {
        return repository.getEmpresaDatos(ruc)
    }
}