package com.fortuna.domain.usecase.Main

import com.fortuna.domain.model.DashBoard.Dashboard
import com.fortuna.domain.repository.MainRepository
import com.fortuna.domain.util.Result
class GetDashboardUseCase(
    private val repository: MainRepository
) {
    suspend operator fun invoke(userId: String): Result<Dashboard> {
        return repository.getDashboard(userId)
    }
}