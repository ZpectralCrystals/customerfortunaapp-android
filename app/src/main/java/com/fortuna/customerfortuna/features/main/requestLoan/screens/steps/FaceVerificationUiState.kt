
package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

data class FaceVerificationUiState(
    val step: Int = 5,
    val totalSteps: Int = 8,
    val isLoading: Boolean = false,
    val isVerified: Boolean = false
)
