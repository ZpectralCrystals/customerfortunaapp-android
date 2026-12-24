package com.fortuna.domain.usecase.Points

import com.fortuna.domain.model.PointsRechargeResult
import com.fortuna.domain.repository.PointsRepository
import com.fortuna.domain.util.Result

class RechargePointsUseCase(
    private val repository: PointsRepository
) {
    suspend operator fun invoke(idUsuario: Int, puntos: Int): Result<PointsRechargeResult> {
        return repository.rechargePoints(idUsuario, puntos)
    }
}