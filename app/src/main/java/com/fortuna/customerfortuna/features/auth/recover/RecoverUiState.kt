package com.fortuna.customerfortuna.features.auth.recover

import com.fortuna.customerfortuna.ui.core.OtpError

data class RecoverUiState(
    val dni: String = "",
    val phone: String = "",
    val phoneMasked: String = "",
    val otpError: OtpError = OtpError.None,
    val tokenTemporal: String? = null,
    val newPassword: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,

    // ✅ NEW: controls PasswordChangedDialog visibility after Step 3 success
    val showPasswordChangedDialog: Boolean = false
)
