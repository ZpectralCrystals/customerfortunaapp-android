
package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

data class PayslipDataUiState(
    val step: Int = 2,
    val totalSteps: Int = 7,
    val isFromReciboHonorarios: Boolean = false,
    val employer: String = "",
    val baseSalary: String = "",
    val otherIncome: String = "",
    val position: String = "",
    val pensionRegime: String = "",
    val sector: String = "",
    val day: String = "",
    val month: String = "",
    val year: String = "",

    val isLoading: Boolean = false,
    val canContinue: Boolean = false,

    val error: String? = null
)
