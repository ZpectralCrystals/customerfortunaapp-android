
package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

data class LoanConfirmationUiState(
    val step: Int = 7,
    val totalSteps: Int = 7,
    val isLoading: Boolean = false,

    val loanAmount: String = "s/00.00",
    val installmentAmount: String = "s/00.00",
    val installmentType: String = "Quincenal/Mensual",
    val installments: String = "1",
    val tea: String = "0%",
    val closingFee: String = "s/00.00",
    val tcea: String = "0%",
    val creditProduct: String = "Préstamo Sin Historial",

    val disbursementMethod: String = "Transferencia bancaria",
    val bankName: String = "",
    val accountNumber: String = "",
    val cci: String = "",
    val accountHolder: String = "",
    val paymentInfo: String = "Deposito a cuenta bancaria a travez de recaudadores autorizados.",

    val contractAccepted: Boolean = false,
    val termsAccepted: Boolean = false,

    val canConfirm: Boolean = false,
    val showBackendError: Boolean = false,
    val backendErrorMessage: String? = null
)
