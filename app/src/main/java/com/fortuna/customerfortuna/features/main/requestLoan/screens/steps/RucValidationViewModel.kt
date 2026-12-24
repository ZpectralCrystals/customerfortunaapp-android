package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortuna.domain.model.LaborValidationOption
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RucValidationViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(RucValidationUiState())
    val uiState = _uiState.asStateFlow()

    // 1. Inicializamos el flujo desde la navegación
    fun initFlow(option: LaborValidationOption) {
        _uiState.update { it.copy(flowType = option) }
    }

    fun onRucChange(input: String) {
        // Filtro solo números, máx 11
        val clean = input.filter { it.isDigit() }.take(11)
        _uiState.update { it.copy(ruc = clean, error = null) }
    }

    fun onValidate() {
        val state = _uiState.value
        val ruc = state.ruc
        val option = state.flowType

        // 2. Validación Dinámica según el tipo
        val isValidPrefix = when (option) {
            LaborValidationOption.BOLETA -> ruc.startsWith("20") // Empresa
            LaborValidationOption.RECIBO_HONORARIOS -> ruc.startsWith("10") // Personal
            else -> false
        }

        if (!isValidPrefix) {
            val msg = if (option == LaborValidationOption.BOLETA)
                "El RUC de empresa debe empezar con 20"
            else
                "El RUC personal debe empezar con 10"

            _uiState.update { it.copy(error = msg) }
            return
        }

        // 3. Simular validación API (Loading state)
        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            delay(1500) // Simula API
            _uiState.update { it.copy(isLoading = false, isSuccess = true) }
        }
    }

    fun onNavigationHandled() {
        _uiState.update { it.copy(isSuccess = false) }
    }
}