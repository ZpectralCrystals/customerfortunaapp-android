package com.fortuna.customerfortuna.features.auth.login

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortuna.domain.model.AuthResult

import com.fortuna.domain.usecase.auth.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())

    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onDniChange(dni: String) { _uiState.update { it.copy(dni = dni) } }
    fun onPasswordChange(password: String) { _uiState.update { it.copy(password = password) } }
    fun onTermsAcceptedChange(accepted: Boolean) { _uiState.update { it.copy(termsAccepted = accepted) } }

    fun onLoginAttempt() {

        val state = _uiState.value
        val currentDni = state.dni
        val currentPass = state.password
        //if (currentPass.isBlank() || !state.termsAccepted) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    showBackendError = false,
                    loginSuccess = false
                )
            }
            val result = loginUseCase(currentDni, currentPass)

            when (result) {
                is AuthResult.Success -> {
                    _uiState.update { it.copy(isLoading = false, loginSuccess = true) }
                }
                is AuthResult.Error -> {
                    _uiState.update { it.copy(isLoading = false, showBackendError = true) }
                }
            }
        }

    }

    fun closeErrorDialog() {
        _uiState.update { it.copy(showBackendError = false) }
    }

    fun onNavigationToHomeHandled() {
        _uiState.update { it.copy(loginSuccess = false, password = "", termsAccepted = false) }
    }

}
