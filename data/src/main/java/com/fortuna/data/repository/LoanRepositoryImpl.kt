
package com.fortuna.data.repository

import com.fortuna.domain.model.LoanOutcome
import com.fortuna.domain.repository.LoanRepository
import javax.inject.Inject

class LoanRepositoryImpl @Inject constructor() : LoanRepository {


    override suspend fun validateRuc(ruc: String): Boolean {

        return true
    }


    override suspend fun submitLoanRequest(amount: Int): LoanOutcome {
        return when {

            amount <= 300 -> LoanOutcome.FIRST_STEP

            amount in 301..1000 -> LoanOutcome.PERSONAL

            else -> LoanOutcome.NOT_APPROVED
        }
    }


    override suspend fun submitLoanApplication(): Boolean {

        return true
    }
}
