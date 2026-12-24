
package com.fortuna.domain.usecase

import com.fortuna.domain.model.GuaranteeSummary
import com.fortuna.domain.repository.GuaranteeRepository

class CalculateGuaranteeSummaryUseCase(
    private val guaranteeRepository: GuaranteeRepository
) {

    suspend operator fun invoke(
        amount: Int,
        installments: Int,
        payDay: Int
    ): GuaranteeSummary {
        return guaranteeRepository.calculateSummary(amount, installments, payDay)
    }
}
