package com.fortuna.customerfortuna.features.profile.deleteaccount

data class DeleteAccountUiState(
    val isLoading: Boolean = false,
    val success: Boolean = false,
    val errorMessage: String? = null
)
