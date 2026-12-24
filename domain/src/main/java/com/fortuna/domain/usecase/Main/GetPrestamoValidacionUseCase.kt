package com.fortuna.domain.usecase.Main

import com.fortuna.domain.model.DashBoard.PrestamoValidacionResult
import com.fortuna.domain.repository.MainRepository
import com.fortuna.domain.util.Result

class GetPrestamoValidacionUseCase(
    private val repository: MainRepository
) {
    suspend operator fun invoke(dni: String): Result<PrestamoValidacionResult> {
        return repository.getPrestamoValidacion(dni)
    }
}
