package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

data class CurrentAddressUiState(
    val step: Int = 5,
    val totalSteps: Int = 7,
    val isLoading: Boolean = false,

    val departamentos: List<String> = emptyList(),
    val provincias: List<String> = emptyList(),
    val distritos: List<String> = emptyList(),

    val department: String = "",
    val province: String = "",
    val district: String = "",

    val address: String = "",

    val isDeclared: Boolean = false,

    val canContinue: Boolean = false
)
