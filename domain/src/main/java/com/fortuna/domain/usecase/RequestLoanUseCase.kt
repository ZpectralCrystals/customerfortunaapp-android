
package com.fortuna.domain.usecase

import com.fortuna.domain.model.LoanOutcome
import com.fortuna.domain.repository.LoanRepository

class RequestLoanUseCase(
    private val loanRepository: LoanRepository
) {
    suspend operator fun invoke(amount: Int): LoanOutcome {
        return loanRepository.submitLoanRequest(amount)
    }
}
