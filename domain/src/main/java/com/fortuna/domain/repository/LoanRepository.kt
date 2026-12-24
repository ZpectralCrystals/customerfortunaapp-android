
package com.fortuna.domain.repository

import com.fortuna.domain.model.LoanOutcome

interface LoanRepository {

    suspend fun validateRuc(ruc: String): Boolean

    suspend fun submitLoanRequest(amount: Int): LoanOutcome

    suspend fun submitLoanApplication(): Boolean
}
