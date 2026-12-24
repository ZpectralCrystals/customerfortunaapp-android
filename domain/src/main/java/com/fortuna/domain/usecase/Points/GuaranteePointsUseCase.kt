package com.fortuna.domain.usecase.Points

import com.fortuna.domain.model.PointsGuaranteeResult
import com.fortuna.domain.model.PointsOperationRequest
import com.fortuna.domain.repository.PointsRepository
import com.fortuna.domain.util.Result
class GuaranteePointsUseCase(
    private val repository: PointsRepository
) {
    suspend operator fun invoke(request: PointsOperationRequest): Result<PointsGuaranteeResult> {
        return repository.guarantee(request)
    }
}