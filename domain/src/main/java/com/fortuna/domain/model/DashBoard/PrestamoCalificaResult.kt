package com.fortuna.domain.model.DashBoard

data class PrestamoCalificaResult(
    val califica: String,
    val nroPrestamos: Int
) {
    val puedeSolicitar: Boolean
        get() = califica.equals("SI", ignoreCase = true)
}