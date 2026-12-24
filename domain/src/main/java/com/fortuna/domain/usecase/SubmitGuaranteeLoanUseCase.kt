
package com.fortuna.domain.usecase

import com.fortuna.domain.repository.GuaranteeRepository

class SubmitGuaranteeLoanUseCase(
    private val guaranteeRepository: GuaranteeRepository
) {

    suspend operator fun invoke(
        amount: Int,
        installments: Int,
        payDay: Int
    ): Boolean {
        return guaranteeRepository.submitGuaranteeLoan(amount, installments, payDay)
    }
}
