
package com.fortuna.customerfortuna.features.guarantee

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortuna.domain.model.GuaranteeSummary
import com.fortuna.domain.model.PointsEvaluateResult
import com.fortuna.domain.model.PointsOperationRequest
import com.fortuna.domain.usecase.Main.GetDashboardUseCase
import com.fortuna.domain.usecase.Points.EvaluatePointsUseCase
import com.fortuna.domain.usecase.Points.GuaranteePointsUseCase
import com.fortuna.domain.util.Result
import com.fortuna.network.util.TokenStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GuaranteeViewModel @Inject constructor(
    private val getDashboardUseCase: GetDashboardUseCase,
    private val evaluatePointsUseCase: EvaluatePointsUseCase,
    private val guaranteePointsUseCase: GuaranteePointsUseCase,
    private val tokenStore: TokenStore
) : ViewModel() {

    private val _uiState = MutableStateFlow(GuaranteeUiState())
    val uiState: StateFlow<GuaranteeUiState> = _uiState

    fun setStep(step: Int) {
        _uiState.update { it.copy(step = step) }
    }

    fun loadAmountStepData() {
        viewModelScope.launch {
            val name = tokenStore.getUserName()?.trim().orEmpty()
            if (name.isNotBlank()) {
                _uiState.update { it.copy(userName = name) }
            }

            val userId = tokenStore.getUserId()
            if (userId.isNullOrBlank()) return@launch

            when (val result = getDashboardUseCase(userId)) {
                is Result.Success -> {
                    _uiState.update {
                        it.copy(
                            puntosDisponibles = result.data.puntosDisponibles.toInt(),
                            puntosEnGarantia = result.data.puntosGarantia.toInt(),
                            puntosPorActivar = result.data.puntosActivar.toInt()
                        )
                    }
                }

                is Result.Error -> Unit
            }
        }
    }

    fun goToStep2() {
        _uiState.update { it.copy(step = 2, showSummary = false) }
    }

    fun onAmountChange(raw: String) {
        val filtered = raw.filter { it.isDigit() }

        _uiState.update { state ->

            if (filtered.isEmpty()) {
                return@update state.copy(
                    amountText = "",
                    submitAttempted = false
                )
            }

            val normalized = filtered
                .trimStart('0')
                .ifEmpty { "0" }

            state.copy(
                amountText = normalized,
                submitAttempted = false,
                showSummary = false,
                showBackendError = false,
                backendErrorMessage = null
            )
        }
    }

    fun markSubmitAttempted() {
        _uiState.update { it.copy(submitAttempted = true) }
    }

    fun onConfirmClick(onValid: (Int) -> Unit) {
        val state = _uiState.value
        if (state.isValidAmount) onValid(state.amountInt)
        else markSubmitAttempted()
    }

    fun onInstallmentsChange(n: Int) {
        _uiState.update {
            it.copy(
                installments = n.coerceIn(1, 12),
                showSummary = false,
                showBackendError = false,
                backendErrorMessage = null
            )
        }
    }

    fun onPayDayChange(day: Int) {
        _uiState.update {
            it.copy(
                payDay = day,
                showSummary = false,
                showBackendError = false,
                backendErrorMessage = null
            )
        }
    }

    fun goToStep3() {
        _uiState.update { it.copy(step = 3) }
    }

    fun onHolderNameChange(value: String) {
        _uiState.update { it.copy(holderName = value) }
    }

    fun onBankSelected(value: String) {
        _uiState.update { s ->
            val isOther = value.equals("Otro", ignoreCase = true)
            s.copy(
                bank = value,
                otherBank = if (isOther) s.otherBank else ""
            )
        }
    }

    fun onOtherBankChange(value: String) {
        _uiState.update { it.copy(otherBank = value) }
    }

    fun onAccountNumberChange(value: String) {

        val filtered = value.filter { it.isDigit() }
        _uiState.update { it.copy(accountNumber = filtered) }
    }

    fun onCciChange(value: String) {
        val filtered = value.filter { it.isDigit() }
        _uiState.update { it.copy(cci = filtered) }
    }

    fun evaluateLoanDetails() {
        viewModelScope.launch {
            val request = buildPointsOperationRequest()
            if (request == null) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        showSummary = false,
                        showBackendError = true,
                        backendErrorMessage = "Sesión inválida, vuelve a iniciar sesión"
                    )
                }
                return@launch
            }
            _uiState.update {
                it.copy(
                    isLoading = true,
                    showBackendError = false,
                    backendErrorMessage = null
                )
            }

            when (val result = evaluatePointsUseCase(request)) {
                is Result.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            showSummary = true,
                            summary = result.data.toGuaranteeSummary()
                        )
                    }
                }

                is Result.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            showSummary = false,
                            showBackendError = true,
                            backendErrorMessage = result.message
                        )
                    }
                }
            }
        }
    }

    fun confirmGuarantee(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val request = buildPointsOperationRequest()
            if (request == null) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        showBackendError = true,
                        backendErrorMessage = "Sesión inválida, vuelve a iniciar sesión"
                    )
                }
                return@launch
            }
            _uiState.update {
                it.copy(
                    isLoading = true,
                    showBackendError = false,
                    backendErrorMessage = null
                )
            }

            when (val result = guaranteePointsUseCase(request)) {
                is Result.Success -> {
                    _uiState.update { it.copy(isLoading = false) }
                    onSuccess()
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

    private suspend fun buildPointsOperationRequest(): PointsOperationRequest? {
        val s = _uiState.value
        val userId = tokenStore.getUserId()?.toIntOrNull() ?: return null
        val payDay = s.payDay ?: return null

        return PointsOperationRequest(
            idUsuario = userId,
            puntos = s.amountInt,
            cuotas = s.installments,
            diaPago = payDay
        )
    }

    private fun PointsEvaluateResult.toGuaranteeSummary(): GuaranteeSummary {
        return GuaranteeSummary(
            monthlyInstallment = asSoles(cuotaMensual),
            tea = tea,
            tcea = tcea,
            creditClosingFee = asSoles(comisionCredito),
            platformFee = asSoles(comision),
            totalToPay = asSoles(totalPagar)
        )
    }

    private fun asSoles(value: String): String {
        val trimmed = value.trim()
        if (trimmed.isEmpty()) return "S/0.00"
        return if (trimmed.startsWith("S/", ignoreCase = true)) trimmed else "S/$trimmed"
    }
}
