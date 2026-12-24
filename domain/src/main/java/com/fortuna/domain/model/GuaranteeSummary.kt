
package com.fortuna.domain.model

data class GuaranteeSummary(
    val monthlyInstallment: String = "S/0.00",
    val tea: String = "35%",
    val tcea: String = "0.00%",
    val creditClosingFee: String = "S/0.00",
    val platformFee: String = "S/42.50",
    val totalToPay: String = "S/0.00"
)
