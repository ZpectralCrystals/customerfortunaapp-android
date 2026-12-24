
package com.fortuna.data.repository

import com.fortuna.domain.model.GuaranteeSummary
import com.fortuna.domain.repository.GuaranteeRepository
import java.util.Locale
import javax.inject.Inject

class GuaranteeRepositoryImpl @Inject constructor() : GuaranteeRepository {

    override suspend fun calculateSummary(
        amount: Int,
        installments: Int,
        payDay: Int
    ): GuaranteeSummary {

        val n = installments.coerceAtLeast(1)

        val tea = 0.35
        val platformFee = 42.50

        if (amount <= 0) {
            return GuaranteeSummary(
                monthlyInstallment = "S/0.00",
                tea = "${(tea * 100).toInt()}%",
                tcea = "0.00%",
                platformFee = money(platformFee),
                totalToPay = "S/0.00"
            )
        }

        val interest = amount * (0.02 * (n - 1))

        val total = amount + platformFee + interest

        val monthly = total / n

        val tcea = ((total / amount.toDouble()) - 1.0) * 100.0

        return GuaranteeSummary(
            monthlyInstallment = money(monthly),
            tea = "${(tea * 100).toInt()}%",
            tcea = percent(tcea),
            platformFee = money(platformFee),
            totalToPay = money(total)
        )
    }


    override suspend fun submitGuaranteeLoan(
        amount: Int,
        installments: Int,
        payDay: Int
    ): Boolean {

        return true
    }

    private fun money(value: Double): String {
        return "S/" + String.format(Locale.US, "%.2f", value)
    }

    private fun percent(value: Double): String {
        return String.format(Locale.US, "%.2f%%", value)
    }
}
