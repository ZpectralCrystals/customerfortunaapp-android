package com.fortuna.domain.usecase.Points

import com.fortuna.domain.model.PointsEvaluateResult
import com.fortuna.domain.model.PointsOperationRequest
import com.fortuna.domain.repository.PointsRepository
import com.fortuna.domain.util.Result
class EvaluatePointsUseCase(
    private val repository: PointsRepository
) {
    suspend operator fun invoke(request: PointsOperationRequest): Result<PointsEvaluateResult> {
        return repository.evaluate(request)
    }
}