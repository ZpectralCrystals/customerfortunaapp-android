package com.fortuna.customerfortuna.features.auth.register

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortuna.domain.model.AuthResult
import com.fortuna.customerfortuna.ui.core.OtpError
import com.fortuna.domain.model.RegisterUserRequest
import com.fortuna.domain.usecase.Catalog.GetDepartamentosUseCase
import com.fortuna.domain.usecase.Catalog.GetDistritosUseCase
import com.fortuna.domain.usecase.Catalog.GetProvinciasUseCase
import com.fortuna.domain.usecase.register.SendRecoverySmsUseCase
import com.fortuna.domain.usecase.auth.LoginGeneralUseCase
import com.fortuna.domain.usecase.auth.LoginUseCase
import com.fortuna.domain.usecase.register.GetUserDataByDniUseCase
import com.fortuna.domain.usecase.register.RegisterUseCase
import com.fortuna.domain.usecase.register.ValidateSmsRegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.fortuna.domain.util.Result

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val loginGeneralUseCase: LoginGeneralUseCase,
    private val loginUseCase: LoginUseCase,
    private val sendRecoverySmsUseCase: SendRecoverySmsUseCase,
    private val validateSmsRegisterUseCase: ValidateSmsRegisterUseCase,
    private val getUserDataByDniUseCase: GetUserDataByDniUseCase,
    private val getDepartamentosUseCase: GetDepartamentosUseCase,
    private val getProvinciasUseCase: GetProvinciasUseCase,
    private val getDistritosUseCase: GetDistritosUseCase,
    private val postRegisterUseCase: RegisterUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    // --- INPUTS BÁSICOS ---
    fun onEmailChange(email: String) { _uiState.update { it.copy(email = email) } }
    fun onTermsAcceptedChange(accepted: Boolean) { _uiState.update { it.copy(termsAccepted = accepted) } }
    fun onPhoneChange(phone: String) { _uiState.update { it.copy(phone = phone) } }
    fun onPasswordChange(password: String) { _uiState.update { it.copy(password = password) } }
    fun onConfirmPasswordChange(confirmPassword: String) { _uiState.update { it.copy(confirmPassword = confirmPassword) } }

    fun onOcupacionChange(value: String) { _uiState.update { it.copy(ocupacion = value) } }
    fun onEstadoCivilSelected(value: String) { _uiState.update { it.copy(estadoCivil = value) } }
    fun onGradoInstruccionSelected(value: String) { _uiState.update { it.copy(gradoInstruccion = value) } }
    fun onComoConocisteSelected(value: String) { _uiState.update { it.copy(comoConociste = value) } }
    fun onDomicilioChange(value: String) { _uiState.update { it.copy(domicilio = value) } }
    fun onIngresoMensualChange(value: String) { _uiState.update { it.copy(ingresoMensual = value) } }
    fun onEmpresaChange(value: String) { _uiState.update { it.copy(empresa = value) } }
    fun onDiaCuotaSelected(value: String) { _uiState.update { it.copy(diaCuota = value) } }

    fun closeErrorDialog() { _uiState.update { it.copy(showError = false, errorMessage = null) } }

    // =====================================================================
    // ✅ NUEVO: LÓGICA DE OTP Y SMS (AUTO-FILL + MANUAL)
    // =====================================================================

    /**
     * Actualiza el código cuando el usuario escribe manualmente o el sistema lo llena.
     */
    fun onCodeChange(code: String) {
        _uiState.update {
            it.copy(
                codeSms = code,
                otpError = OtpError.None,
                otpErrorMessage = null
            )
        }
    }

    /**
     * Se llama desde la UI (SmsReceiver) cuando Google detecta el SMS automáticamente.
     */
    fun onSmsReceived(code: String) {
        Log.d("REGISTER_SMS", "Auto-fill SMS code: $code")
        onCodeChange(code)
        // Opcional: Podrías llamar a validarCodigoSms(code, ...) aquí si quieres validación inmediata.
    }

    fun setOtpError(error: OtpError, message: String? = null) {
        _uiState.update {
            it.copy(
                otpError = error,
                otpErrorMessage = message
            )
        }
    }

    /**
     * Envía el SMS. Se asegura de incluir el prefijo 51 si es necesario.
     */
    suspend fun onRequestSmsRegister(): Boolean {
        val dni = uiState.value.dni
        val phone = uiState.value.phone

        Log.d("REGISTER_SMS", "Enviando SMS -> DNI: $dni, Phone: $phone")

        val ok = sendRecoverySmsUseCase(dni, phone)

        if (ok) {
            Log.d("REGISTER_SMS", "✅ SMS enviado correctamente")
        } else {
            Log.e("REGISTER_SMS", "❌ Error al enviar SMS")
        }
        return ok
    }

    fun validarCodigoSms(
        code: String,
        onSuccess: () -> Unit
    ) {
        val cleanCode = code.filter(Char::isDigit).take(6)
        if (cleanCode.length != 6) {
            setOtpError(
                error = OtpError.Incorrect,
                message = "El código debe tener 6 dígitos."
            )
            return
        }

        val dni = uiState.value.dni
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    otpError = OtpError.None,
                    otpErrorMessage = null
                )
            }

            try {
                // Validación contra el backend real
                val isValid = validateSmsRegisterUseCase(dni, cleanCode)
                if (isValid) {
                    _uiState.update {
                        it.copy(
                            otpError = OtpError.None,
                            otpErrorMessage = null
                        )
                    }
                    onSuccess()
                } else {
                    setOtpError(
                        error = OtpError.Incorrect,
                        message = "Código incorrecto o expirado."
                    )
                }
            } catch (e: Exception) {
                setOtpError(
                    error = OtpError.None,
                    message = "No se pudo validar el código. Inténtalo nuevamente."
                )
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    // =====================================================================
    // --- RESTO DE TU LÓGICA ORIGINAL (LOGIN, DATA, UBIGEO, REGISTRO) ---
    // =====================================================================

    fun onLoginGeneralAttempt() {
        viewModelScope.launch {
            val result = loginGeneralUseCase()
            when (result) {
                is AuthResult.Success -> Log.d("AUTH_GENERAL_FLOW", "login provisional exitoso")
                is AuthResult.Error -> Log.d("AUTH_GENERAL_FLOW", "login provisional error")
            }
        }
    }

    fun setDniFromLogin(dni: String) {
        if (dni.isNotBlank()) {
            _uiState.update { it.copy(dni = dni.trim()) }
        } else {
            Log.d("REGISTER_DNI", "❌ dni llegó vacío / blank, no se guarda")
        }
    }

    fun fetchUserByDni() {
        val dni = uiState.value.dni
        viewModelScope.launch {
            when (val result = getUserDataByDniUseCase(dni)) {
                is Result.Success -> {
                    val user = result.data
                    _uiState.update {
                        it.copy(
                            nombres = user.nombres.trim(),
                            apellidos = user.apellidos.trim()
                        )
                    }
                    Log.d("DATA_DNI", "success user data fetched")
                }
                is Result.Error -> {
                    Log.d("DATA_DNI", "error fetching user data")
                }
            }
        }
    }

    // --- UBIGEO ---

    fun fetchDepartamentos() {
        viewModelScope.launch {
            val departamentos = getDepartamentosUseCase()
            _uiState.update { it.copy(departamentos = departamentos) }
        }
    }

    fun onDepartamentoSelected(dep: String) {
        if (dep.isBlank()) return
        _uiState.update {
            it.copy(
                departamentoPicked = dep,
                provinciaPicked = "",
                distritoPicked = "",
                provincias = emptyList(),
                distritos = emptyList(),
                isLoadingUbigeo = true
            )
        }
        viewModelScope.launch {
            val provincias = getProvinciasUseCase(dep)
            _uiState.update {
                it.copy(
                    provincias = provincias,
                    isLoadingUbigeo = false
                )
            }
        }
    }

    fun onProvinciaSelected(prov: String) {
        val dep = uiState.value.departamentoPicked
        if (dep.isBlank() || prov.isBlank()) return
        _uiState.update {
            it.copy(
                provinciaPicked = prov,
                distritoPicked = "",
                distritos = emptyList(),
                isLoadingUbigeo = true
            )
        }
        viewModelScope.launch {
            val distritos = getDistritosUseCase(dep, prov)
            _uiState.update {
                it.copy(
                    distritos = distritos,
                    isLoadingUbigeo = false
                )
            }
        }
    }

    fun onDistritoSelected(dist: String) {
        if (dist.isBlank()) return
        _uiState.update { it.copy(distritoPicked = dist) }
    }

    // --- REGISTRO FINAL ---

    fun onConfirmRegister() {
        val s = _uiState.value
        Log.d("REGISTER_STATE", "UI STATE -> $s")

        if (s.dni.isBlank()) return
        if (s.nombres.isBlank()) return
        if (s.apellidos.isBlank()) return
        if (s.phone.isBlank()) return
        if (s.email.isBlank()) return
        if (s.password.isBlank()) return
        if (s.password != s.confirmPassword) {
            _uiState.update { it.copy(showError = true, errorMessage = "Las contraseñas no coinciden") }
            return
        }
        // Validaciones básicas de campos obligatorios
        if (s.departamentoPicked.isBlank() || s.provinciaPicked.isBlank() || s.distritoPicked.isBlank()) return
        if (s.domicilio.isBlank()) return
        if (s.ingresoMensual.isBlank()) return
        if (s.diaCuota.isBlank()) return
        if (s.empresa.isBlank()) return

        val request = RegisterUserRequest(
            dni = s.dni,
            nombres = s.nombres,
            apellidos = s.apellidos,
            empresa = s.empresa,
            ingresoMensual = s.ingresoMensual.toIntOrNull() ?: 0,
            ocupacion = s.ocupacion,
            estadoCivil = s.estadoCivil,
            gradoInstruccion = s.gradoInstruccion,
            diaCuota = s.diaCuota.toIntOrNull() ?: 0,
            celular = s.phone,
            correo = s.email,
            comoConociste = s.comoConociste,
            departamento = s.departamentoPicked,
            provincia = s.provinciaPicked,
            distrito = s.distritoPicked,
            domicilio = s.domicilio,
            password = s.password
        )

        Log.d("REGISTER_REQUEST", "Enviando request: $request")
        onRegisterSubmit(request)
    }

    fun onRegisterSuccessHandled() {
        _uiState.update { it.copy(registerSuccess = false) }
    }

    fun onRegisterSubmit(request: RegisterUserRequest) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    showError = false,
                    registerSuccess = false
                )
            }

            // 1. Intentamos registrar al usuario
            when (val result = postRegisterUseCase(request)) {
                is Result.Success -> {
                    Log.d("REGISTER_FLOW", "Registro exitoso, iniciando login automático...")

                    // 2. Si el registro es exitoso, hacemos login interno
                    val loginResult = loginUseCase(request.dni, request.password)

                    when (loginResult) {
                        is AuthResult.Success -> {
                            Log.d("REGISTER_FLOW", "Login automático exitoso")
                            _uiState.update {
                                it.copy(
                                    isLoading = false,
                                    registerSuccess = true
                                )
                            }
                        }
                        is AuthResult.Error -> {
                            Log.e("REGISTER_FLOW", "Falló el login automático post-registro")
                            _uiState.update {
                                it.copy(
                                    isLoading = false,
                                    showError = true,
                                    errorMessage = "Tu cuenta fue creada, pero ocurrió un problema al iniciar sesión."
                                )
                            }
                        }
                    }
                }

                is Result.Error -> {
                    Log.e("REGISTER_FLOW", "Error en el registro: ${result.message}")
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            showError = true,
                            errorMessage = result.message ?: "Ocurrió un error al registrar tu cuenta."
                        )
                    }
                }
            }
        }
    }
}
