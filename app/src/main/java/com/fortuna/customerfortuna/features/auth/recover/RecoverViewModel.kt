package com.fortuna.customerfortuna.features.auth.recover

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortuna.customerfortuna.ui.core.OtpError
import com.fortuna.domain.usecase.recovery.ChangePasswordUseCase
import com.fortuna.domain.usecase.recovery.RequestRecoverySmsUseCase
import com.fortuna.domain.usecase.recovery.ValidateRecoverySmsUseCase
import com.fortuna.domain.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecoverViewModel @Inject constructor(
    private val requestRecoverySmsUseCase: RequestRecoverySmsUseCase,
    private val validateRecoverySmsUseCase: ValidateRecoverySmsUseCase,
    private val changePasswordUseCase: ChangePasswordUseCase
) : ViewModel() {

    companion object {
        private const val TAG = "RECOVER_VM"
    }

    private val _uiState = MutableStateFlow(RecoverUiState())
    val uiState: StateFlow<RecoverUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<RecoverEvent>(
        replay = 0,
        extraBufferCapacity = 1
    )
    val events: SharedFlow<RecoverEvent> = _events.asSharedFlow()

    // -----------------------------
    // UI updaters
    // -----------------------------
    fun onDniChange(dni: String) {
        val filtered = dni.filter { it.isDigit() }.take(8)
        Log.d(TAG, "onDniChange: '$filtered'")
        _uiState.update { it.copy(dni = filtered) }
    }

    fun onPhoneChange(phone: String) {
        val filtered = phone.filter { it.isDigit() }.take(9)
        Log.d(TAG, "onPhoneChange: '$filtered'")
        _uiState.update { it.copy(phone = filtered) }
    }

    fun onPhoneMaskedChange(masked: String) {
        _uiState.update { it.copy(phoneMasked = masked) }
    }

    fun setOtpError(error: OtpError) {
        _uiState.update { it.copy(otpError = error) }
    }

    fun onNewPasswordChange(password: String) {
        _uiState.update { it.copy(newPassword = password) }
    }

    fun onConfirmPasswordChange(confirmPassword: String) {
        _uiState.update { it.copy(confirmPassword = confirmPassword) }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    // ✅ NEW: dialog handlers
    fun dismissPasswordChangedDialog() {
        _uiState.update { it.copy(showPasswordChangedDialog = false) }
    }

    fun onPasswordChangedGoToLogin() {
        Log.d(TAG, "PasswordChangedDialog confirmed -> navigate to login and clear flow")
        clearRecoveryFlow()
        _events.tryEmit(RecoverEvent.NavigateToLogin)
    }

    // -----------------------------
    // STEP 1
    // -----------------------------
    fun sendRecoverySms() {
        val currentState = _uiState.value

        Log.d(TAG, "========================================")
        Log.d(TAG, "STEP 1: sendRecoverySms() CALLED")
        Log.d(TAG, "DNI: '${currentState.dni}' (length=${currentState.dni.length})")
        Log.d(TAG, "Phone: '${currentState.phone}' (length=${currentState.phone.length})")
        Log.d(TAG, "========================================")

        if (currentState.dni.length != 8) {
            Log.e(TAG, "VALIDATION FAILED: DNI must be 8 digits")
            _uiState.update { it.copy(errorMessage = "El DNI debe tener 8 dígitos") }
            return
        }

        if (currentState.phone.length != 9) {
            Log.e(TAG, "VALIDATION FAILED: Phone must be 9 digits")
            _uiState.update { it.copy(errorMessage = "El celular debe tener 9 dígitos") }
            return
        }

        _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        Log.d(TAG, "Loading state set to TRUE")

        viewModelScope.launch {
            Log.d(TAG, "Coroutine launched - calling requestRecoverySmsUseCase...")

            try {
                val result = requestRecoverySmsUseCase(currentState.dni, currentState.phone)
                Log.d(TAG, "UseCase returned: $result")

                when (result) {
                    is Result.Success -> {
                        Log.d(TAG, "✓ STEP 1 SUCCESS: SMS sent!")
                        _uiState.update { it.copy(isLoading = false) }
                        _events.emit(RecoverEvent.NavigateToOtp)
                    }
                    is Result.Error -> {
                        Log.e(TAG, "✗ STEP 1 FAILED: ${result.message}")
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = result.message ?: "Error al enviar SMS"
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "✗ STEP 1 EXCEPTION: ${e.message}", e)
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Error inesperado: ${e.message}"
                    )
                }
            }
        }
    }

    // -----------------------------
    // STEP 2
    // -----------------------------
    fun validateOtpAndGetToken(code: String) {
        val currentState = _uiState.value

        Log.d(TAG, "========================================")
        Log.d(TAG, "STEP 2: validateOtpAndGetToken() CALLED")
        Log.d(TAG, "DNI: '${currentState.dni}'")
        Log.d(TAG, "Code: '$code' (length=${code.length})")
        Log.d(TAG, "========================================")

        if (code.length != 6) {
            Log.e(TAG, "VALIDATION FAILED: Code must be 6 digits")
            _uiState.update {
                it.copy(
                    otpError = OtpError.Incorrect,
                    errorMessage = "El código debe tener 6 dígitos"
                )
            }
            return
        }

        _uiState.update { it.copy(isLoading = true, errorMessage = null, otpError = OtpError.None) }

        viewModelScope.launch {
            Log.d(TAG, "Coroutine launched - calling validateRecoverySmsUseCase...")

            try {
                val result = validateRecoverySmsUseCase(currentState.dni, code)
                Log.d(TAG, "UseCase returned: $result")

                when (result) {
                    is Result.Success -> {
                        val tokenTemporal = result.data
                        Log.d(TAG, "✓ STEP 2 SUCCESS: Token received (${tokenTemporal.take(30)}...)")

                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                tokenTemporal = tokenTemporal,
                                otpError = OtpError.None
                            )
                        }

                        _events.emit(RecoverEvent.NavigateToChangePassword)
                    }
                    is Result.Error -> {
                        Log.e(TAG, "✗ STEP 2 FAILED: ${result.message}")
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                otpError = OtpError.Incorrect,
                                errorMessage = result.message ?: "Código inválido"
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "✗ STEP 2 EXCEPTION: ${e.message}", e)
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        otpError = OtpError.Incorrect,
                        errorMessage = "Error inesperado: ${e.message}"
                    )
                }
            }
        }
    }

    // -----------------------------
    // STEP 3
    // -----------------------------
    fun changePassword() {
        val currentState = _uiState.value

        Log.d(TAG, "========================================")
        Log.d(TAG, "STEP 3: changePassword() CALLED")
        Log.d(TAG, "TokenTemporal present: ${!currentState.tokenTemporal.isNullOrBlank()}")
        Log.d(TAG, "NewPassword length: ${currentState.newPassword.length}")
        Log.d(TAG, "========================================")

        val tokenTemporal = currentState.tokenTemporal
        if (tokenTemporal.isNullOrBlank()) {
            Log.e(TAG, "VALIDATION FAILED: No tokenTemporal!")
            _uiState.update {
                it.copy(errorMessage = "Sesión expirada. Por favor, vuelve a iniciar el proceso.")
            }
            return
        }

        if (currentState.newPassword.isBlank()) {
            Log.e(TAG, "VALIDATION FAILED: Password is blank")
            _uiState.update { it.copy(errorMessage = "Ingresa tu nueva contraseña") }
            return
        }

        if (currentState.newPassword.length < 6) {
            Log.e(TAG, "VALIDATION FAILED: Password too short")
            _uiState.update { it.copy(errorMessage = "La contraseña debe tener al menos 6 caracteres") }
            return
        }

        if (currentState.newPassword != currentState.confirmPassword) {
            Log.e(TAG, "VALIDATION FAILED: Passwords don't match")
            _uiState.update { it.copy(errorMessage = "Las contraseñas no coinciden") }
            return
        }

        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            Log.d(TAG, "Coroutine launched - calling changePasswordUseCase...")

            try {
                val result = changePasswordUseCase(tokenTemporal, currentState.newPassword)
                Log.d(TAG, "UseCase returned: $result")

                when (result) {
                    is Result.Success -> {
                        Log.d(TAG, "✓ STEP 3 SUCCESS: Password changed!")

                        // ✅ Show dialog instead of navigating immediately
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                showPasswordChangedDialog = true
                            )
                        }

                        // ✅ DO NOT emit NavigateToLogin here
                    }
                    is Result.Error -> {
                        Log.e(TAG, "✗ STEP 3 FAILED: ${result.message}")
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = result.message ?: "Error al cambiar contraseña"
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "✗ STEP 3 EXCEPTION: ${e.message}", e)
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Error inesperado: ${e.message}"
                    )
                }
            }
        }
    }

    // -----------------------------
    // Cleanup
    // -----------------------------
    fun clearRecoveryFlow() {
        Log.d(TAG, "Clearing recovery flow state")
        _uiState.value = RecoverUiState()
    }
}
