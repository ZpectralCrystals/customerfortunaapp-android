package com.fortuna.domain.model.DashBoard

data class PrestamoValidacionResult(
    val habilitado: String,
    val descripcion: String
) {
    val estaHabilitado: Boolean
        get() = habilitado.equals("SI", ignoreCase = true)
}
