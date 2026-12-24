package com.fortuna.customerfortuna.features.profile.deleteaccount

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortuna.domain.usecase.DeleteAccountUseCase
import com.fortuna.network.util.TokenStore
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val deleteAccountUseCase: DeleteAccountUseCase,
    private val tokenStore: TokenStore
) : ViewModel() {

    private val _uiState = MutableStateFlow(DeleteAccountUiState())
    val uiState: StateFlow<DeleteAccountUiState> = _uiState.asStateFlow()

    private val _userId = MutableStateFlow<String?>(null)
    val userId: StateFlow<String?> = _userId.asStateFlow()

    init {
        viewModelScope.launch {
            _userId.value = tokenStore.getUserId()
        }
    }

    fun deleteAccount(userId: String) {
        if (_uiState.value.isLoading) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, success = false, errorMessage = null) }

            val resolvedId = userId.takeIf { it.isNotBlank() } ?: tokenStore.getUserId()

            if (resolvedId.isNullOrBlank()) {
                _uiState.update {
                    it.copy(isLoading = false, errorMessage = "Sesión inválida")
                }
                return@launch
            }

            val result = deleteAccountUseCase(resolvedId)

            result
                .onSuccess {
                    tokenStore.clear()
                    _uiState.update { it.copy(isLoading = false, success = true) }
                }
                .onFailure { throwable ->
                    val error = throwable.message?.trim().takeIf { !it.isNullOrBlank() }
                        ?: "Error inesperado"
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error
                        )
                    }
                }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    companion object {
        const val POINTS_ERROR_MESSAGE = "La cuenta tiene puntos disponibles o garantizados"

        fun isDeleteBlockedMessage(message: String): Boolean {
            val normalized = message.lowercase()
            return normalized.contains(POINTS_ERROR_MESSAGE.lowercase()) ||
                normalized.contains("puntos") ||
                normalized.contains("garantizados") ||
                normalized.contains("prestamo") ||
                normalized.contains("préstamo") ||
                normalized.contains("no se puede eliminar")
        }
    }
}
