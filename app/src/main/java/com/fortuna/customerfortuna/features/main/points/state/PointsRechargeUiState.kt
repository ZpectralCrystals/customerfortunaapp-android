package com.fortuna.customerfortuna.features.main.points.state

import kotlin.math.roundToInt

data class PointsRechargeUiState(
    val amountText: String = "",
    val showValidation: Boolean = false,
    val isLoading: Boolean = false,
    val showBackendError: Boolean = false,
    val backendErrorMessage: String? = null,

    val step: Int = 1,
    val totalSteps: Int = 2,

    val minAmount: Double = 300.0,
    val maxAmount: Double = 3000.0,

    val commissionRate: Double = 0.0
) {

    val amount: Double get() = amountText.toDoubleOrNull() ?: 0.0

    val isValidAmount: Boolean get() = amount in minAmount..maxAmount

    val valorRecarga: Double get() = amount
    val comision: Double get() = amount * commissionRate

    val puntosARecargar: Int get() = amount.roundToInt()

    val totalAPagar: Double get() = valorRecarga + comision
}

fun sanitizeMoney(input: String): String {
    if (input.isBlank()) return ""

    val filtered = buildString(input.length) {
        input.forEach { ch ->
            if (ch.isDigit() || ch == '.') append(ch)
        }
    }

    val firstDot = filtered.indexOf('.')
    val normalized = if (firstDot >= 0) {
        val before = filtered.substring(0, firstDot)
        val after = filtered.substring(firstDot + 1).replace(".", "")
        "$before.$after"
    } else {
        filtered
    }

    val parts = normalized.split('.')
    return when (parts.size) {
        1 -> parts[0]
        else -> parts[0] + "." + parts[1].take(2)
    }
}

fun money(value: Double): String = "%.2f".format(value)
