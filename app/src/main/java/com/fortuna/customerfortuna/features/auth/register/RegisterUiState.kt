package com.fortuna.customerfortuna.features.auth.register

import com.fortuna.customerfortuna.ui.core.OtpError

data class RegisterUiState(

    val dni: String = "",
    val nombres: String = "",
    val apellidos: String = "",

    val email: String = "",
    val phone: String = "",
    val termsAccepted: Boolean = false,

    val password: String = "",
    val confirmPassword: String = "",
    val codeSms: String = "",
    val otpError: OtpError = OtpError.None,
    val otpErrorMessage: String? = null,

    val empresa: String = "",
    val ingresoMensual: String = "",
    val ocupacion: String = "",
    val estadoCivil: String = "",
    val gradoInstruccion: String = "",

    val comoConociste: String = "",

    val domicilio: String = "",

    val departamentos: List<String> = emptyList(),
    val provincias: List<String> = emptyList(),
    val distritos: List<String> = emptyList(),

    val departamentoPicked: String = "",
    val provinciaPicked: String = "",
    val distritoPicked: String = "",

    val diaCuota: String = "",

    val isLoadingUbigeo: Boolean = false,
    val isLoading: Boolean = false,
    val registerSuccess: Boolean = false,
    val showError: Boolean = false,
    val errorMessage: String? = null
)