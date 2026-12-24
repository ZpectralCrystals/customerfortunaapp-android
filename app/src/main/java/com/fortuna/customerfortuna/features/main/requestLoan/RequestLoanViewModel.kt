package com.fortuna.customerfortuna.features.main.requestLoan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortuna.domain.model.LaborValidationOption
import com.fortuna.domain.model.LoanOutcome
import com.fortuna.domain.usecase.RequestLoanUseCase
import com.fortuna.domain.usecase.Main.GetPrestamoCalificaUseCase
import com.fortuna.domain.usecase.Main.GetPrestamoValidacionUseCase
import com.fortuna.domain.usecase.auth.RefreshSessionUseCase
import com.fortuna.domain.util.Result
import com.fortuna.network.util.TokenStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.json.JSONObject
import javax.inject.Inject

@HiltViewModel
class RequestLoanViewModel @Inject constructor(
    private val requestLoanUseCase: RequestLoanUseCase,
    private val getPrestamoCalificaUseCase: GetPrestamoCalificaUseCase,
    private val getPrestamoValidacionUseCase: GetPrestamoValidacionUseCase,
    private val refreshSessionUseCase: RefreshSessionUseCase,
    private val tokenStore: TokenStore
) : ViewModel() {

    private val _uiState = MutableStateFlow(RequestLoanUiState())
    val uiState: StateFlow<RequestLoanUiState> = _uiState

    fun ensurePrestamoValidacionLoaded() {
        val state = _uiState.value
        if (state.isLoading || state.prestamoHabilitado != null) return

        viewModelScope.launch {
            val dni = tokenStore.getToken()?.let(::extractJwtSub)
            if (dni.isNullOrBlank()) {
                _uiState.update {
                    it.copy(
                        prestamoHabilitado = false,
                        prestamoValidacionMensaje = "No se pudo obtener el DNI del usuario."
                    )
                }
                return@launch
            }

            when (val result = runPrestamoValidacionWithRefresh(dni)) {
                is Result.Success -> {
                    _uiState.update {
                        it.copy(
                            prestamoHabilitado = result.data.estaHabilitado,
                            prestamoValidacionMensaje = result.data.descripcion
                        )
                    }
                }

                is Result.Error -> {
                    _uiState.update {
                        it.copy(
                            prestamoHabilitado = false,
                            prestamoValidacionMensaje = result.message
                        )
                    }
                }
            }
        }
    }

    fun onMinus() = _uiState.update { s ->
        val next = (s.amount - s.step).coerceAtLeast(0)
        s.copy(amount = next, error = null)
    }

    fun onPlus() = _uiState.update { s ->
        val next = (s.amount + s.step).coerceAtMost(s.maxAmount)
        s.copy(amount = next, error = null)
    }

    fun onAmountChange(raw: Int) = _uiState.update { s ->
        val next = raw.coerceIn(0, s.maxAmount)
        s.copy(amount = next, error = null)
    }

    fun onSubmit() {
        val s = uiState.value

        if (!s.canSubmit) {
            _uiState.update { it.copy(error = "Monto inválido") }
            return
        }

        // 1. Encendemos el loader y limpiamos errores/navegación previa
        _uiState.update { it.copy(isLoading = true, error = null, navigateOutcome = null) }

        viewModelScope.launch {
            // Backend expects DNI; it is carried in our JWT "sub" claim.
            val dni = tokenStore.getToken()?.let(::extractJwtSub)
            if (dni.isNullOrBlank()) {
                _uiState.update { it.copy(isLoading = false, error = "Sesión inválida") }
                return@launch
            }

            when (val result = runPrestamoCalificaWithRefresh(dni)) {
                is Result.Success -> {
                    delay(700)

                    val outcome = if (result.data.puedeSolicitar) {
                        LoanOutcome.FIRST_STEP
                    } else {
                        LoanOutcome.NOT_APPROVED
                    }

                    // 3. Apagamos el loader y disparamos la navegación
                    _uiState.update { it.copy(isLoading = false, navigateOutcome = outcome) }
                }

                is Result.Error -> {
                    // En caso de error, apagamos el loader inmediatamente
                    _uiState.update { it.copy(isLoading = false, error = result.message) }
                }
            }
        }
    }

    private fun extractJwtSub(token: String): String? {
        val parts = token.split(".")
        if (parts.size < 2) return null
        val payloadB64 = parts[1]

        val payloadJson = try {
            val decoded = android.util.Base64.decode(
                payloadB64,
                android.util.Base64.URL_SAFE or android.util.Base64.NO_PADDING or android.util.Base64.NO_WRAP
            )
            String(decoded, Charsets.UTF_8)
        } catch (_: Exception) {
            return null
        }

        return runCatching { JSONObject(payloadJson).optString("sub") }
            .getOrNull()
            ?.takeIf { it.isNotBlank() }
    }

    fun onNavigationConsumed() {
        _uiState.update { it.copy(navigateOutcome = null) }
    }

    fun updateLaborOption(option: LaborValidationOption) {
        _uiState.update { it.copy(laborOption = option) }
    }

    private suspend fun runPrestamoCalificaWithRefresh(dni: String): Result<com.fortuna.domain.model.DashBoard.PrestamoCalificaResult> {
        val firstAttempt = getPrestamoCalificaUseCase(dni)
        if (firstAttempt !is Result.Error || firstAttempt.message != "HTTP 403") {
            return firstAttempt
        }

        return when (refreshSessionUseCase(dni)) {
            is com.fortuna.domain.model.AuthResult.Success -> getPrestamoCalificaUseCase(dni)
            is com.fortuna.domain.model.AuthResult.Error -> Result.Error("Sesión expirada")
        }
    }

    private suspend fun runPrestamoValidacionWithRefresh(dni: String): Result<com.fortuna.domain.model.DashBoard.PrestamoValidacionResult> {
        val firstAttempt = getPrestamoValidacionUseCase(dni)
        if (firstAttempt !is Result.Error || firstAttempt.message != "HTTP 403") {
            return firstAttempt
        }

        return when (refreshSessionUseCase(dni)) {
            is com.fortuna.domain.model.AuthResult.Success -> getPrestamoValidacionUseCase(dni)
            is com.fortuna.domain.model.AuthResult.Error -> Result.Error("Sesión expirada")
        }
    }
}
