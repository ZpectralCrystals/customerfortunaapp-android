package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps


import com.fortuna.domain.model.LaborValidationOption

data class RucValidationUiState(
    val step: Int = 1,
    val totalSteps: Int = 7,
    val ruc: String = "",
    val flowType: LaborValidationOption = LaborValidationOption.BOLETA, // Por defecto
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
) {
    // Regla básica de UI: 11 dígitos y no cargando
    val canContinue: Boolean
        get() = ruc.length == 11 && !isLoading
}
