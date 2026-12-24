
package com.fortuna.customerfortuna.features.main.requestLoan

import com.fortuna.domain.model.LaborValidationOption
import com.fortuna.domain.model.LoanOutcome

data class RequestLoanUiState(
    val amount: Int = 0,
    val isLoading: Boolean = false,
    val minAmount: Int = 0,
    val maxAmount: Int = 1000000000,
    val step: Int = 100,
    val error: String? = null,
    val prestamoHabilitado: Boolean? = null,
    val prestamoValidacionMensaje: String? = null,
    val navigateOutcome: LoanOutcome? = null,
    val laborOption: LaborValidationOption? = null
) {

    val canMinus: Boolean get() = amount > 0 && !isLoading

    val canPlus: Boolean get() = amount < maxAmount && !isLoading

    val canSubmit: Boolean
        get() = amount >= minAmount && amount > 0 && !isLoading && error == null && prestamoHabilitado == true
}
