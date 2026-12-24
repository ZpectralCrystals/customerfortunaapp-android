package com.fortuna.domain.usecase.Main
import com.fortuna.domain.model.DashBoard.PrestamoRegistroRequest
import com.fortuna.domain.model.DashBoard.PrestamoRegistroResult
import com.fortuna.domain.repository.MainRepository
import com.fortuna.domain.util.Result
class RegistrarPrestamoUseCase(
    private val repository: MainRepository
) {
    suspend operator fun invoke(request: PrestamoRegistroRequest): Result<PrestamoRegistroResult> {
        return repository.registrarPrestamo(request)
    }
}