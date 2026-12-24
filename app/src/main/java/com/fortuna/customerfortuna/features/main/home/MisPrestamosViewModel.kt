package com.fortuna.customerfortuna.features.main.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortuna.domain.usecase.Main.GetDashboardUseCase
import com.fortuna.domain.util.Result
import com.fortuna.network.util.TokenStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MisPrestamosViewModel @Inject constructor(
    private val getDashboardUseCase: GetDashboardUseCase,
    private val tokenStore: TokenStore
) : ViewModel() {

    private val _uiState = MutableStateFlow(MisPrestamosUiState())
    val uiState: StateFlow<MisPrestamosUiState> = _uiState.asStateFlow()

    init {

        fetchDetallePrestamo()
    }

    fun fetchDetallePrestamo() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            val userId = tokenStore.getUserId()

            if (userId.isNullOrBlank()) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Sesión inválida"
                    )
                }
                return@launch
            }

            when (val result = getDashboardUseCase(userId)) {
                is Result.Success -> {
                    _uiState.update { current ->
                        current.copy(
                            isLoading = false,
                            dashboard = result.data,
                            errorMessage = null
                        )
                    }
                    Log.d("MIS_PRESTAMOS_VM", "Detalle de préstamo obtenido con éxito")
                }

                is Result.Error -> {
                    _uiState.update { current ->
                        current.copy(
                            isLoading = false,
                            errorMessage = result.message,
                            dashboard = null
                        )
                    }
                    Log.e("MIS_PRESTAMOS_VM", "Error obteniendo detalle: ${result.message}")
                }
            }
        }
    }
}