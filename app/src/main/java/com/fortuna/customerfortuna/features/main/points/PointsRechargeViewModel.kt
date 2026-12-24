package com.fortuna.customerfortuna.features.main.points

import androidx.lifecycle.viewModelScope
import androidx.lifecycle.ViewModel
import com.fortuna.customerfortuna.features.main.points.state.PointsRechargePayState
import com.fortuna.customerfortuna.features.main.points.state.PointsRechargeUiState
import com.fortuna.customerfortuna.features.main.points.state.sanitizeMoney
import com.fortuna.domain.usecase.Points.RechargePointsUseCase
import com.fortuna.domain.util.Result
import com.fortuna.network.util.TokenStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class PointsRechargeViewModel @Inject constructor(
    private val rechargePointsUseCase: RechargePointsUseCase,
    private val tokenStore: TokenStore
) : ViewModel() {

    private val _uiState = MutableStateFlow(PointsRechargeUiState())
    val uiState: StateFlow<PointsRechargeUiState> = _uiState.asStateFlow()

    private val _payState: MutableStateFlow<PointsRechargePayState?> =
        MutableStateFlow(null)

    val payState: StateFlow<PointsRechargePayState?> =
        _payState.asStateFlow()

    fun onAmountChange(input: String) {
        _uiState.update { current ->
            current.copy(
                amountText = sanitizeMoney(input),
                showValidation = true,
                showBackendError = false,
                backendErrorMessage = null
            )
        }
    }

    fun confirmRecharge() {
        val state = _uiState.value
        if (!state.isValidAmount) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    showBackendError = false,
                    backendErrorMessage = null
                )
            }

            val userId = tokenStore.getUserId()?.toIntOrNull()
            if (userId == null) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        showBackendError = true,
                        backendErrorMessage = "Sesión inválida, vuelve a iniciar sesión"
                    )
                }
                return@launch
            }

            when (val result = rechargePointsUseCase(userId, state.puntosARecargar)) {
                is Result.Success -> {
                    val confirmedAmount = result.data.puntosConfirmados
                        .replace(",", ".")
                        .toDoubleOrNull()
                        ?: state.amount

                    _payState.value = PointsRechargePayState(
                        amount = confirmedAmount,
                        movementNumber = result.data.nroMovimiento.ifBlank { generateMovementNumber() },
                        dateText = result.data.fecha.ifBlank { nowFormatted() },
                        whatsappPhoneE164 = "51993531820",
                        whatsappDisplay = "993 531 820",
                        totalSteps = state.totalSteps
                    )
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            showBackendError = false,
                            backendErrorMessage = null
                        )
                    }
                }

                is Result.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            showBackendError = true,
                            backendErrorMessage = result.message
                        )
                    }
                }
            }
        }
    }

    fun closeErrorDialog() {
        _uiState.update {
            it.copy(
                showBackendError = false,
                backendErrorMessage = null
            )
        }
    }

    fun resetFlow() {
        _uiState.value = PointsRechargeUiState()
        _payState.value = null
    }

    private fun generateMovementNumber(): String {
        return UUID.randomUUID()
            .toString()
            .replace("-", "")
            .take(8)
            .uppercase()
    }

    private fun nowFormatted(): String {
        val sdf = SimpleDateFormat("dd MMM yyyy hh:mm a", Locale.forLanguageTag("es-PE"))
        return sdf.format(Date())
    }
}
