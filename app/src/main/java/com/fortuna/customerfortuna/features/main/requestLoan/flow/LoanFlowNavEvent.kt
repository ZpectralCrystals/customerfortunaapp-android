package com.fortuna.customerfortuna.features.main.requestLoan.flow

sealed class LoanFlowNavEvent {
    data object GoStep02Payslip : LoanFlowNavEvent()
    data object GoStep03LoanProposal : LoanFlowNavEvent()

    data object GoStep04IdentityIntro : LoanFlowNavEvent()
    data class LaunchIdentiaFlow(val idSession: String, val endPoint: String) : LoanFlowNavEvent()
    data object GoStep04IdentitySuccess : LoanFlowNavEvent()

    data object GoStep06CurrentAddress : LoanFlowNavEvent()
    data object GoStep07AddBankAccount : LoanFlowNavEvent()
    data object GoStep08LoanConfirmation : LoanFlowNavEvent()
    data object GoStep09SelfieConfirmation : LoanFlowNavEvent()

    data object GoLoanSuccess : LoanFlowNavEvent()
    data object GoLoanNotApproved : LoanFlowNavEvent()
}
