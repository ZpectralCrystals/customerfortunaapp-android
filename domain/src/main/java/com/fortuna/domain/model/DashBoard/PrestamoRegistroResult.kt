package com.fortuna.domain.model.DashBoard

data class PrestamoRegistroResult(
    val codigo: String,
    val mensaje: String
) {
    val fueExitoso: Boolean
        get() = codigo.equals("OK", ignoreCase = true)
}