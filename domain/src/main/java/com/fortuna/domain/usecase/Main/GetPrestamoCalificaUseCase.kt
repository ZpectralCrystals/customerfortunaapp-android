package com.fortuna.domain.usecase.Main
import com.fortuna.domain.model.DashBoard.PrestamoCalificaResult
import com.fortuna.domain.repository.MainRepository
import com.fortuna.domain.util.Result
class GetPrestamoCalificaUseCase(
    private val repository: MainRepository
) {
    suspend operator fun invoke(dni: String): Result<PrestamoCalificaResult> {
        return repository.getPrestamoCalifica(dni)
    }
}