package com.fortuna.customerfortuna.features.main.home

import com.fortuna.domain.model.DashBoard.Dashboard

data class MisPrestamosUiState(
    val isLoading: Boolean = false,
    val dashboard: Dashboard? = null,
    val errorMessage: String? = null
)
