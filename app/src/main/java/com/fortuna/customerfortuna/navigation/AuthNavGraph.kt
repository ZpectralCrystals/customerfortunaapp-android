package com.fortuna.customerfortuna.navigation

import android.util.Log
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.fortuna.core.utils.maskPhone
import com.fortuna.customerfortuna.features.auth.login.LoginPasswordScreen
import com.fortuna.customerfortuna.features.auth.login.LoginScreen
import com.fortuna.customerfortuna.features.auth.login.LoginViewModel
import com.fortuna.customerfortuna.features.auth.recover.RecoverChangePasswordScreen
import com.fortuna.customerfortuna.features.auth.recover.RecoverEvent
import com.fortuna.customerfortuna.features.auth.recover.RecoverOtpScreen
import com.fortuna.customerfortuna.features.auth.recover.RecoverPasswordScreen
import com.fortuna.customerfortuna.features.auth.recover.RecoverViewModel
import com.fortuna.customerfortuna.features.auth.register.CreatePasswordScreen
import com.fortuna.customerfortuna.features.auth.register.RegisterEmailScreen
import com.fortuna.customerfortuna.features.auth.register.RegisterPhoneScreen
import com.fortuna.customerfortuna.features.auth.register.RegisterViewModel
import com.fortuna.customerfortuna.features.auth.register.ValidateIdentityScreen
import com.fortuna.customerfortuna.features.auth.register.VerifyPhoneScreen
import com.fortuna.customerfortuna.ui.core.OtpError
import kotlinx.coroutines.launch

fun NavGraphBuilder.authNavGraph(
    navController: NavHostController
) {
    navigation(
        route = Route.Auth.route,
        startDestination = Route.AuthLogin.route
    ) {

        // =====================================================================
        // LOGIN SUB-GRAPH
        // =====================================================================
        navigation(
            route = Route.AuthLogin.route,
            startDestination = Route.Login.route
        ) {
            composable(Route.Login.route) { backStackEntry ->
                val parentEntry = remember(navController) { navController.getBackStackEntry(Route.AuthLogin.route) }
                val loginVm: LoginViewModel = hiltViewModel(parentEntry)
                val state by loginVm.uiState.collectAsState()

                val successMessage = backStackEntry.savedStateHandle
                    .get<String>(Route.Login.MESSAGE_ARG)
                    ?.takeIf { it.isNotBlank() }

                LaunchedEffect(successMessage) {
                    if (!successMessage.isNullOrBlank()) {
                        backStackEntry.savedStateHandle.remove<String>(Route.Login.MESSAGE_ARG)
                    }
                }

                LoginScreen(
                    dni = state.dni,
                    onDniChange = loginVm::onDniChange,
                    successMessage = successMessage,
                    onLogin = { navController.navigate(Route.LoginPassword.route) },
                    onGoToRegister = { navController.navigate(Route.AuthRegister.route) }
                )
            }

            composable(Route.LoginPassword.route) {
                val parentEntry = remember(navController) { navController.getBackStackEntry(Route.AuthLogin.route) }
                val loginVm: LoginViewModel = hiltViewModel(parentEntry)
                val state by loginVm.uiState.collectAsState()

                LaunchedEffect(state.loginSuccess) {
                    if (state.loginSuccess) {
                        Log.d("AUTH_FLOW", "Login success detected, navigating to Main")
                        loginVm.onNavigationToHomeHandled()

                        navController.navigate(Route.Main.route) {
                            popUpTo(Route.Auth.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                }

                LoginPasswordScreen(
                    dni = state.dni,
                    password = state.password,
                    accepted = state.termsAccepted,
                    onPasswordChange = loginVm::onPasswordChange,
                    onAcceptedChange = loginVm::onTermsAcceptedChange,
                    isLoading = state.isLoading,
                    showBackendError = state.showBackendError,
                    onDismissError = loginVm::closeErrorDialog,
                    onLogin = { loginVm.onLoginAttempt() },
                    onRecoverPassword = {
                        navController.navigate(Route.AuthRecover.route)
                    },
                    onGoToRegister = { navController.navigate(Route.AuthRegister.route) }
                )
            }
        }

        // =====================================================================
        // REGISTER SUB-GRAPH
        // =====================================================================
        navigation(
            route = Route.AuthRegister.route,
            startDestination = Route.RegisterEmail.route
        ) {

            composable(Route.RegisterEmail.route) {
                val registerEntry = remember(navController) { navController.getBackStackEntry(Route.AuthRegister.route) }
                val registerVm: RegisterViewModel = hiltViewModel(registerEntry)
                val state by registerVm.uiState.collectAsState()

                // Intentar obtener DNI si viene del login fallido
                val loginEntry = remember(navController) {
                    try { navController.getBackStackEntry(Route.AuthLogin.route) } catch (e: Exception) { null }
                }

                if (loginEntry != null) {
                    val loginVm: LoginViewModel = hiltViewModel(loginEntry)
                    val loginState by loginVm.uiState.collectAsState()
                    LaunchedEffect(loginState.dni) {
                        registerVm.setDniFromLogin(loginState.dni)
                    }
                }

                LaunchedEffect(Unit) {
                    registerVm.onLoginGeneralAttempt()
                }

                RegisterEmailScreen(
                    step = 1,
                    totalSteps = 5,
                    email = state.email,
                    onEmailChange = registerVm::onEmailChange,
                    accepted = state.termsAccepted,
                    onAcceptedChange = registerVm::onTermsAcceptedChange,
                    onBack = { navController.popBackStack() },
                    onNext = { navController.navigate(Route.RegisterPhone.route) }
                )
            }

            composable(Route.RegisterPhone.route) {
                val parentEntry = remember(navController) { navController.getBackStackEntry(Route.AuthRegister.route) }
                val registerVm: RegisterViewModel = hiltViewModel(parentEntry)
                val state by registerVm.uiState.collectAsState()
                val scope = rememberCoroutineScope()

                RegisterPhoneScreen(
                    step = 2,
                    totalSteps = 5,
                    phone = state.phone,
                    onPhoneChange = registerVm::onPhoneChange,
                    onBack = { navController.popBackStack() },
                    onNext = {
                        scope.launch {
                            val ok = registerVm.onRequestSmsRegister()
                            if (ok) navController.navigate(Route.VerifyPhone.route)
                        }
                    }
                )
            }

            composable(Route.VerifyPhone.route) {
                val parentEntry = remember(navController) { navController.getBackStackEntry(Route.AuthRegister.route) }
                val registerVm: RegisterViewModel = hiltViewModel(parentEntry)
                val state by registerVm.uiState.collectAsState()

                VerifyPhoneScreen(
                    step = 3,
                    totalSteps = 5,
                    phoneMasked = maskPhone(state.phone),
                    onBack = { navController.popBackStack() },
                    onNext = { code ->
                        registerVm.validarCodigoSms(
                            code = code,
                            onSuccess = { navController.navigate(Route.CreatePassword.route) }
                        )
                    },
                    viewModel = registerVm
                )
            }

            composable(Route.CreatePassword.route) {
                val parentEntry = remember(navController) { navController.getBackStackEntry(Route.AuthRegister.route) }
                val registerVm: RegisterViewModel = hiltViewModel(parentEntry)
                val state by registerVm.uiState.collectAsState()

                CreatePasswordScreen(
                    step = 4,
                    totalSteps = 5,
                    password = state.password,
                    onPasswordChange = registerVm::onPasswordChange,
                    confirmPassword = state.confirmPassword,
                    onConfirmPasswordChange = registerVm::onConfirmPasswordChange,
                    onBack = { navController.popBackStack() },
                    onNext = { navController.navigate(Route.ValidateIdentity.route) }
                )
            }

            composable(Route.ValidateIdentity.route) {
                val parentEntry = remember(navController) { navController.getBackStackEntry(Route.AuthRegister.route) }
                val registerVm: RegisterViewModel = hiltViewModel(parentEntry)
                val state by registerVm.uiState.collectAsState()

                LaunchedEffect(Unit) {
                    registerVm.fetchUserByDni()
                    if (state.departamentos.isEmpty()) {
                        registerVm.fetchDepartamentos()
                    }
                }

                ValidateIdentityScreen(
                    step = 5,
                    totalSteps = 5,
                    dni = state.dni,
                    nombres = state.nombres,
                    apellidos = state.apellidos,
                    ocupacion = state.ocupacion,
                    estadoCivil = state.estadoCivil,
                    gradoInstruccion = state.gradoInstruccion,
                    comoConociste = state.comoConociste,
                    domicilio = state.domicilio,

                    showError = state.showError,
                    errorMessage = state.errorMessage ?: "Ocurrió un error inesperado",
                    showSuccess = state.registerSuccess,

                    onDismissError = {
                        registerVm.closeErrorDialog()
                        navController.navigate(Route.Login.route) {
                            popUpTo(Route.Auth.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onSuccessGoHome = {
                        registerVm.onRegisterSuccessHandled()
                        navController.navigate(Route.Main.route) {
                            popUpTo(Route.Auth.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onBack = { navController.popBackStack() },
                    onConfirm = registerVm::onConfirmRegister,
                    departamentos = state.departamentos,
                    provincias = state.provincias,
                    distritos = state.distritos,
                    departamentoPicked = state.departamentoPicked,
                    provinciaPicked = state.provinciaPicked,
                    distritoPicked = state.distritoPicked,
                    isLoadingUbigeo = state.isLoadingUbigeo,
                    ingresoMensual = state.ingresoMensual,
                    empresa = state.empresa,
                    diaCuota = state.diaCuota,
                    onDepartamentoSelected = registerVm::onDepartamentoSelected,
                    onProvinciaSelected = registerVm::onProvinciaSelected,
                    onDistritoSelected = registerVm::onDistritoSelected,
                    onOcupacionChange = registerVm::onOcupacionChange,
                    onEstadoCivilSelected = registerVm::onEstadoCivilSelected,
                    onGradoInstruccionSelected = registerVm::onGradoInstruccionSelected,
                    onComoConocisteSelected = registerVm::onComoConocisteSelected,
                    onDomicilioChange = registerVm::onDomicilioChange,
                    onIngresoMensualChange = registerVm::onIngresoMensualChange,
                    onEmpresaChange = registerVm::onEmpresaChange,
                    onDiaCuotaSelected = registerVm::onDiaCuotaSelected
                )
            }
        }

        // =====================================================================
        // RECOVER SUB-GRAPH
        // =====================================================================
        navigation(
            route = Route.AuthRecover.route,
            startDestination = Route.RecoverPassword.route
        ) {
            composable(Route.RecoverPassword.route) {
                val parentEntry = remember(navController) { navController.getBackStackEntry(Route.AuthRecover.route) }
                val recoverVm: RecoverViewModel = hiltViewModel(parentEntry)

                RecoverPasswordScreen(
                    navController = navController,
                    viewModel = recoverVm
                )
            }

            composable(Route.RecoverOtp.route) {
                val parentEntry = remember(navController) { navController.getBackStackEntry(Route.AuthRecover.route) }
                val recoverVm: RecoverViewModel = hiltViewModel(parentEntry)
                val state by recoverVm.uiState.collectAsState()

                LaunchedEffect(Unit) {
                    recoverVm.events.collect { event ->
                        if (event is RecoverEvent.NavigateToChangePassword) {
                            navController.navigate(Route.RecoverChangePassword.route)
                        }
                    }
                }

                RecoverOtpScreen(
                    phoneMasked = state.phoneMasked,
                    error = state.otpError,
                    isLoading = state.isLoading,
                    onClearError = { recoverVm.setOtpError(OtpError.None) },
                    onBack = { navController.popBackStack() },
                    onNext = { otp -> recoverVm.validateOtpAndGetToken(otp) },
                    onResend = { recoverVm.setOtpError(OtpError.None) }
                )
            }

            composable(Route.RecoverChangePassword.route) {
                val parentEntry = remember(navController) { navController.getBackStackEntry(Route.AuthRecover.route) }
                val recoverVm: RecoverViewModel = hiltViewModel(parentEntry)
                val state by recoverVm.uiState.collectAsState()

                LaunchedEffect(Unit) {
                    recoverVm.events.collect { event ->
                        if (event is RecoverEvent.NavigateToLogin) {
                            navController.navigate(Route.Login.route) {
                                popUpTo(Route.Auth.route) { inclusive = true }
                                launchSingleTop = true
                            }
                        }
                    }
                }

                RecoverChangePasswordScreen(
                    password = state.newPassword,
                    confirmPassword = state.confirmPassword,
                    isLoading = state.isLoading,
                    errorMessage = state.errorMessage,
                    showPasswordChangedDialog = state.showPasswordChangedDialog,
                    onPasswordChange = recoverVm::onNewPasswordChange,
                    onConfirmPasswordChange = recoverVm::onConfirmPasswordChange,
                    onBack = { navController.popBackStack() },
                    onClearError = recoverVm::clearError,
                    onSave = { recoverVm.changePassword() },
                    onGoToLogin = { recoverVm.onPasswordChangedGoToLogin() },
                    onDismissPasswordChangedDialog = { recoverVm.dismissPasswordChangedDialog() }
                )
            }
        }
    }
}
