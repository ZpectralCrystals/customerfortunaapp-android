
package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

data class IdentityVerificationUiState(
    val step: Int = 4,
    val totalSteps: Int = 7,
    val isLoading: Boolean = false,
    val isUploaded: Boolean = false,
    val selfieBase64: String? = null,
    val showBackendError: Boolean = false,
    val backendErrorMessage: String? = null
)
