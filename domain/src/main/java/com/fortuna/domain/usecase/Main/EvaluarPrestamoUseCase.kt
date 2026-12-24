package com.fortuna.domain.usecase.Main
import com.fortuna.domain.model.DashBoard.PrestamoEvaluacionResult
import com.fortuna.domain.model.DashBoard.PrestamoEvaluarRequest
import com.fortuna.domain.repository.MainRepository
import com.fortuna.domain.util.Result
class EvaluarPrestamoUseCase(
    private val repository: MainRepository
) {
    suspend operator fun invoke(request: PrestamoEvaluarRequest): Result<PrestamoEvaluacionResult> {
        return repository.evaluarPrestamo(request)
    }
}