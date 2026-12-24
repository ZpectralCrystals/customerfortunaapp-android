package com.fortuna.domain.repository

import com.fortuna.domain.model.PointsEvaluateResult
import com.fortuna.domain.model.PointsGuaranteeResult
import com.fortuna.domain.model.PointsOperationRequest
import com.fortuna.domain.model.PointsRechargeResult
import com.fortuna.domain.util.Result
interface PointsRepository {

    suspend fun rechargePoints(idUsuario: Int, puntos: Int): Result<PointsRechargeResult>

    suspend fun evaluate(request: PointsOperationRequest): Result<PointsEvaluateResult>

    suspend fun guarantee(request: PointsOperationRequest): Result<PointsGuaranteeResult>
}