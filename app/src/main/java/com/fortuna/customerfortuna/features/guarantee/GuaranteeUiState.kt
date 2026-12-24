package com.fortuna.customerfortuna.features.guarantee

import com.fortuna.domain.model.GuaranteeSummary

data class GuaranteeUiState(

    val userName: String = "Sonia",
    val puntosDisponibles: Int = 475,
    val puntosEnGarantia: Int = 0,
    val puntosPorActivar: Int = 0,

    val step: Int = 1,
    val totalSteps: Int = 3,

    val amountText: String = "0",
    val submitAttempted: Boolean = false,

    val availableInstallments: List<Int> = (1..12).toList(),
    val installments: Int = 1,
    val payDay: Int? = null,
    val showSummary: Boolean = false,

    val summary: GuaranteeSummary = GuaranteeSummary(),

    val holderName: String = "",
    val bank: String = "",
    val otherBank: String = "",
    val accountNumber: String = "",
    val cci: String = "",

    val isLoading: Boolean = false,
    val showBackendError: Boolean = false,
    val backendErrorMessage: String? = null
) {
    val amountInt: Int get() = amountText.toIntOrNull() ?: 0

    val isValidAmount: Boolean get() = amountInt in 1..puntosDisponibles

    val showValidation: Boolean get() = (amountInt > 0) || submitAttempted

    val isOtherBankEnabled: Boolean get() = bank.equals("Otro", ignoreCase = true)

    val canContinueBank: Boolean
        get() {
            if (holderName.isBlank()) return false
            if (bank.isBlank()) return false
            if (isOtherBankEnabled && otherBank.isBlank()) return false
            if (accountNumber.isBlank()) return false
            if (cci.isBlank()) return false
            return true
        }
}
