package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

data class LoanProposalUiState(
    val isLoading: Boolean = false,

    val step: Int = 3,
    val totalSteps: Int = 7,

    val rangeText: String = "Solicita desde s/40 hasta s/50",

    val amount: String = "40",
    val canIncreaseAmount: Boolean = true,
    val canDecreaseAmount: Boolean = false, // Por defecto en false porque empieza en 300 (mínimo)

    val paidWith: String = "",

    // ✅ Propiedades para la lógica dinámica de Día de Pago
    val payDay: String = "15",
    val payDayOptions: List<String> = listOf("15", "30"), // Configura tus opciones reales aquí
    val isPayDayFixed: Boolean = true, // true si monto <= 500

    val installmentType: String = "Quincenal",

    val firstInstallmentDate: String = "11/12/2025",

    val monthlyInstallment: String = "",
    val tea: String = "",
    val tcea: String = "",
    val closingFee: String = "",
    val platformFee: String = "",
    val totalToPay: String = "",

    val showSummary: Boolean = false,

    val canSubmit: Boolean = false
)
