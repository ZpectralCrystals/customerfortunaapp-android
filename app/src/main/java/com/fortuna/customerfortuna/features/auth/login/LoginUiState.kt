
package com.fortuna.customerfortuna.features.auth.login

data class LoginUiState(

    val dni: String = "",
    val password: String = "",
    val termsAccepted: Boolean = false,

    val isLoading: Boolean = false,
    val loginSuccess: Boolean = false,
    val showBackendError: Boolean = false,
)
