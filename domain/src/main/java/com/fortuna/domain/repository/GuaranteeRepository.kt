
package com.fortuna.domain.repository

import com.fortuna.domain.model.GuaranteeSummary

interface GuaranteeRepository {

    suspend fun calculateSummary(
        amount: Int,
        installments: Int,
        payDay: Int
    ): GuaranteeSummary

    suspend fun submitGuaranteeLoan(
        amount: Int,
        installments: Int,
        payDay: Int
    ): Boolean
}
