
package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

data class SelfieConfirmationUiState(
    val step: Int = 7,
    val totalSteps: Int = 7,
    val isLoading: Boolean = false,

    val isConfirmed: Boolean = false,
    val showBackendError: Boolean = false,
    val backendErrorMessage: String? = null,

    val disbursementTitle: String = "En Desembolso",
    val disbursementDescription: String =
        "Podrás ver el desembolso en tu cuenta bancaria en un plazo no mayor a 30 minutos, en el siguiente horario:",
    val weekdaySchedule: String = "Lunes a Viernes     8:30am a 6:00pm",
    val saturdaySchedule: String = "Sábados                 8:30am a 1:00pm"
)
