
package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

data class AddBankAccountUiState(
    val step: Int = 6,
    val totalSteps: Int = 7,
    val isLoading: Boolean = false,

    val holderName: String = "",

    val bank: String = "",
    val otherBank: String = "",
    val isOtherBankEnabled: Boolean = false,

    val accountNumber: String = "",
    val cci: String = "",

    val canContinue: Boolean = false
)
