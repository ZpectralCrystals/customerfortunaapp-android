package com.fortuna.customerfortuna.navigation

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.fortuna.domain.model.LoanOutcome
import com.fortuna.domain.model.LaborValidationOption
import com.fortuna.customerfortuna.features.main.requestLoan.RequestLoanTabScreen
import com.fortuna.customerfortuna.features.main.requestLoan.RequestLoanViewModel
import com.fortuna.customerfortuna.features.main.requestLoan.flow.LoanFlowNavEvent
import com.fortuna.customerfortuna.features.main.requestLoan.flow.LoanFlowViewModel
import com.fortuna.customerfortuna.features.main.requestLoan.screens.*
import com.fortuna.customerfortuna.features.main.requestLoan.screens.steps.*
import com.fortuna.customerfortuna.navigation.BottomBarItem
import kotlinx.coroutines.flow.collectLatest
import pe.identia.flow.FlowActivity

fun NavGraphBuilder.loanNavGraph(navController: NavController) {

    fun goHomeFromLoanFlow() {
        navController.currentBackStackEntry
            ?.savedStateHandle
            ?.set("refresh_home_dashboard", true)
        navController.navigate(BottomBarItem.Home.route) {
            popUpTo(Route.LoanGraph.route) { inclusive = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    navigation(
        route = Route.LoanGraph.route,
        startDestination = Route.LoanRequest.route
    ) {

        // ==========================================
        // 0. PANTALLA INICIAL (Calculadora)
        // ==========================================
        composable(Route.LoanRequest.route) {
            val parentEntry = remember(navController) { navController.getBackStackEntry(Route.LoanGraph.route) }
            val vm: RequestLoanViewModel = hiltViewModel(parentEntry)
            val state by vm.uiState.collectAsState()

            RequestLoanTabScreen(vm = vm)

            LaunchedEffect(state.navigateOutcome) {
                val outcome = state.navigateOutcome ?: return@LaunchedEffect
                when (outcome) {
                    LoanOutcome.FIRST_STEP -> navController.navigate(Route.LoanResultFirstStep.route)
                    LoanOutcome.NOT_APPROVED -> navController.navigate(Route.LoanNotApproved.route)
                    LoanOutcome.PERSONAL -> navController.navigate(Route.LoanResultPersonal.route)
                }
                vm.onNavigationConsumed()
            }
        }

        // ==========================================
        // PANTALLAS PREVIAS AL WIZARD
        // ==========================================
        composable(Route.LoanResultFirstStep.route) {
            LoanResultFirstStepScreen(
                onRequest = { navController.navigate(Route.LoanLaborValidation.route) }
            )
        }

        composable(Route.LoanResultPersonal.route) {
            LoanResultPersonalScreen(
                onRequest = { navController.navigate(Route.LoanLaborValidation.route) }
            )
        }

        composable(Route.LoanNotApproved.route) {
            val context = LocalContext.current
            LoanNotApprovedScreen(
                onGuaranteeWithPoints = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://bankerito.com/auth/login"))
                    context.startActivity(intent)
                }
            )
        }

        // ==========================================
        // SELECCIÓN DE TIPO DE TRABAJO
        // ==========================================
        composable(Route.LoanLaborValidation.route) {
            val vm = sharedLoanVm(navController)

            LaborValidationScreen(
                onBack = { navController.popBackStack() },
                onOptionSelected = { option ->
                    when (option) {
                        LaborValidationOption.NINGUNO -> {
                            navController.navigate(Route.LoanNotApproved.route)
                        }
                        else -> {
                            vm.initLaborDataFlow(option)
                            navController.navigate(Route.LoanStep02PayslipData.route)
                        }
                    }
                }
            )
        }

        // ==========================================
        // WIZARD STEP 01: RUC (Dinámico 10 o 20)
        // ==========================================
        composable(Route.LoanStep01RucEmployer.route) {
            val vm = sharedLoanVm(navController)
            val step01 by vm.step01.collectAsState()

            LaunchedEffect(vm) {
                vm.navEvents.collectLatest { event ->
                    when (event) {
                        LoanFlowNavEvent.GoStep02Payslip ->
                            navController.navigate(Route.LoanStep02PayslipData.route)
                        LoanFlowNavEvent.GoLoanNotApproved ->
                            navController.navigate(Route.LoanNotApproved.route)
                        else -> Unit
                    }
                }
            }

            // Esta pantalla ahora debe ser capaz de renderizar textos para Empresa o Personal
            // basándose en step01.flowType (que configuramos en LaborValidation)
            RucValidationStepScreen (
                uiState = step01,
                onBack = { navController.popBackStack() },
                onRucChange = vm::onRucChange,
                onValidate = vm::onValidateRuc,
                onSuccess = { /* Navigation handled via navEvents */ }
            )
        }

        // ==========================================
        // WIZARD STEP 02: DATOS DE INGRESOS
        // ==========================================
        composable(Route.LoanStep02PayslipData.route) {
            val vm = sharedLoanVm(navController)
            val step02 by vm.step02.collectAsState()

            LaunchedEffect(vm) {
                vm.navEvents.collectLatest { event ->
                    when (event) {
                        LoanFlowNavEvent.GoStep03LoanProposal ->
                            navController.navigate(Route.LoanStep03LoanProposal.route)
                        else -> Unit
                    }
                }
            }

            PayslipDataScreen(
                uiState = step02,
                onBack = { navController.popBackStack() },
                onEmployerChange = vm::onEmployerChange,
                onBaseSalaryChange = vm::onBaseSalaryChange,
                onOtherIncomeChange = vm::onOtherIncomeChange,
                onPositionChange = vm::onPositionChange,
                onPensionRegimeSelected = vm::onPensionRegimeSelected,
                onSectorSelected = vm::onSectorSelected,
                onDayChange = vm::onDayChange,
                onMonthChange = vm::onMonthChange,
                onYearChange = vm::onYearChange,
                onNext = vm::onPayslipNext
            )
        }

        // ==========================================
        // WIZARD STEP 03: PROPUESTA DE PRÉSTAMO
        // ==========================================
        composable(Route.LoanStep03LoanProposal.route) {
            val vm = sharedLoanVm(navController)
            val step03 by vm.step03.collectAsState()

            LaunchedEffect(Unit) {
                vm.setLoanProposalDefaults()
            }

            LaunchedEffect(vm) {
                vm.navEvents.collectLatest { event ->
                    when (event) {
                        LoanFlowNavEvent.GoStep04IdentityIntro ->
                            navController.navigate(Route.LoanStep04IdentityIntro.route)
                        LoanFlowNavEvent.GoStep06CurrentAddress ->
                            navController.navigate(Route.LoanStep06CurrentAddress.route)
                        else -> Unit
                    }
                }
            }

            LoanProposalScreen(
                uiState = step03,
                onBack = { navController.popBackStack() },
                onDecreaseAmount = vm::onDecreaseAmount,
                onIncreaseAmount = vm::onIncreaseAmount,
                onPaidWithSelected = vm::onPaidWithSelected,
                onPayDaySelected = vm::onPayDaySelected,
                onSubmit = vm::onLoanProposalSubmit
            )
        }

        // ==========================================
        // WIZARD STEP 04: VALIDACIÓN IDENTIDAD
        // ==========================================
        composable(Route.LoanStep04IdentityIntro.route) {
            val vm = sharedLoanVm(navController)
            val uiState by vm.step04.collectAsState()
            val context = LocalContext.current

            val identiaLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.StartActivityForResult()
            ) { result ->
                val response = result.data?.getStringExtra("response")
                if (!response.isNullOrBlank()) {
                    vm.onIdentityBiometryResult(response)
                } else if (result.resultCode == Activity.RESULT_OK) {
                    vm.onIdentityBiometryResult(response)
                } else {
                    vm.onIdentityBiometryCancelled()
                }
            }

            val cameraPermissionLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestPermission()
            ) { granted ->
                if (granted) {
                    vm.onIdentityIntroNext()
                } else {
                    vm.onIdentityCameraPermissionDenied()
                }
            }

            LaunchedEffect(vm) {
                vm.navEvents.collectLatest { event ->
                    when (event) {
                        is LoanFlowNavEvent.LaunchIdentiaFlow -> {
                            val intent = Intent(context, FlowActivity::class.java).apply {
                                putExtra("idSession", event.idSession)
                                putExtra("endPoint", event.endPoint)
                            }
                            identiaLauncher.launch(intent)
                        }
                        LoanFlowNavEvent.GoStep04IdentitySuccess ->
                            navController.navigate(Route.LoanStep04IdentitySuccess.route)
                        else -> Unit
                    }
                }
            }

            IdentityVerificationIntroScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onNext = {
                    if (ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                    ) {
                        vm.onIdentityIntroNext()
                    } else {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                },
                onDismissError = vm::closeIdentityErrorDialog,
                onGoHome = ::goHomeFromLoanFlow
            )
        }

        composable(Route.LoanStep04IdentitySuccess.route) {
            val vm = sharedLoanVm(navController)
            val uiState by vm.step04.collectAsState()

            LaunchedEffect(vm) {
                vm.navEvents.collectLatest { event ->
                    when (event) {
                        LoanFlowNavEvent.GoStep06CurrentAddress ->
                            navController.navigate(Route.LoanStep06CurrentAddress.route)
                        else -> Unit
                    }
                }
            }

            IdentityVerificationSuccessScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onContinue = vm::onIdentitySuccessContinue
            )
        }

        // ==========================================
        // WIZARD STEP 06: DIRECCIÓN ACTUAL
        // ==========================================
        composable(Route.LoanStep06CurrentAddress.route) {
            val vm = sharedLoanVm(navController)
            val step06 by vm.step06.collectAsState()

            LaunchedEffect(Unit) {
                if (step06.departamentos.isEmpty()) {
                    vm.fetchStep06Departamentos()
                }
            }

            LaunchedEffect(vm) {
                vm.navEvents.collectLatest { event ->
                    when (event) {
                        LoanFlowNavEvent.GoStep07AddBankAccount ->
                            navController.navigate(Route.LoanStep07AddBankAccount.route)
                        else -> Unit
                    }
                }
            }

            CurrentAddressScreen(
                uiState = step06,
                onBack = { navController.popBackStack() },
                onDepartmentClick = { /* compat */ },
                onProvinceClick = { /* compat */ },
                onDistrictClick = { /* compat */ },
                onAddressChange = vm::onAddressChange,
                onDeclaredChange = vm::onDeclaredChange,
                onDepartmentSelected = vm::onDepartmentSelected,
                onProvinceSelected = vm::onProvinceSelected,
                onDistrictSelected = vm::onDistrictSelected,
                onContinue = vm::onCurrentAddressContinue
            )
        }

        // ==========================================
        // WIZARD STEP 07: CUENTA BANCARIA
        // ==========================================
        composable(Route.LoanStep07AddBankAccount.route) {
            val vm = sharedLoanVm(navController)
            val step07 by vm.step07.collectAsState()

            LaunchedEffect(vm) {
                vm.navEvents.collectLatest { event ->
                    when (event) {
                        LoanFlowNavEvent.GoStep08LoanConfirmation ->
                            navController.navigate(Route.LoanStep08LoanConfirmation.route)
                        else -> Unit
                    }
                }
            }

            AddBankAccountScreen(
                uiState = step07,
                onBack = { navController.popBackStack() },
                onHolderNameChange = vm::onHolderNameChange,
                onBankSelected = vm::onBankSelected,
                onOtherBankChange = vm::onOtherBankChange,
                onAccountNumberChange = vm::onAccountNumberChange,
                onCciChange = vm::onCciChange,
                onContinue = vm::onAddBankContinue
            )
        }

        // ==========================================
        // WIZARD STEP 08: CONFIRMACIÓN FINAL
        // ==========================================
        composable(Route.LoanStep08LoanConfirmation.route) {
            val vm = sharedLoanVm(navController)
            val step08 by vm.step08.collectAsState()

            LaunchedEffect(Unit) { vm.syncStep08FromPrevious() }

            LaunchedEffect(vm) {
                vm.navEvents.collectLatest { event ->
                    when (event) {
                        LoanFlowNavEvent.GoStep09SelfieConfirmation ->
                            navController.navigate(Route.LoanStep09SelfieConfirmation.route)
                        LoanFlowNavEvent.GoLoanSuccess ->
                            navController.navigate(Route.LoanSuccess.route) {
                                popUpTo(Route.LoanGraph.route) { inclusive = true }
                            }
                        else -> Unit
                    }
                }
            }

            LoanConfirmationScreen(
                uiState = step08,
                onBack = { navController.popBackStack() },
                onContractAcceptedChange = vm::onContractAcceptedChange,
                onTermsAcceptedChange = vm::onTermsAcceptedChange,
                onConfirm = vm::onConfirmLoan,
                onDismissError = vm::closeLoanConfirmationErrorDialog,
                onGoHome = ::goHomeFromLoanFlow
            )
        }

        composable(Route.LoanStep09SelfieConfirmation.route) {
            val vm = sharedLoanVm(navController)
            val uiState by vm.step09.collectAsState()
            val context = LocalContext.current

            val identiaLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.StartActivityForResult()
            ) { result ->
                val response = result.data?.getStringExtra("response")
                if (!response.isNullOrBlank()) {
                    vm.onConfirmLoanBiometryResult(response)
                } else if (result.resultCode == Activity.RESULT_OK) {
                    vm.onConfirmLoanBiometryResult(response)
                } else {
                    vm.onConfirmLoanBiometryCancelled()
                }
            }

            val cameraPermissionLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestPermission()
            ) { granted ->
                if (granted) {
                    vm.onConfirmSelfieStep()
                } else {
                    vm.onConfirmLoanCameraPermissionDenied()
                }
            }

            LaunchedEffect(vm) {
                vm.navEvents.collectLatest { event ->
                    when (event) {
                        is LoanFlowNavEvent.LaunchIdentiaFlow -> {
                            val intent = Intent(context, FlowActivity::class.java).apply {
                                putExtra("idSession", event.idSession)
                                putExtra("endPoint", event.endPoint)
                            }
                            identiaLauncher.launch(intent)
                        }
                        LoanFlowNavEvent.GoLoanSuccess ->
                            navController.navigate(Route.LoanSuccess.route) {
                                popUpTo(Route.LoanGraph.route) { inclusive = true }
                            }
                        else -> Unit
                    }
                }
            }

            SelfieConfirmationScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onConfirmSelfie = {
                    if (ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                    ) {
                        vm.onConfirmSelfieStep()
                    } else {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                },
                onDismissError = vm::closeSelfieConfirmationErrorDialog,
                onGoHome = ::goHomeFromLoanFlow
            )
        }

        // ==========================================
        // SUCCESS SCREEN
        // ==========================================
        composable(Route.LoanSuccess.route) {
            LoanSuccessScreen(
                onGoHome = {
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("refresh_home_dashboard", true)
                    navController.navigate(BottomBarItem.Home.route) {
                        popUpTo(Route.LoanGraph.route) { inclusive = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}

// Helper para obtener el ViewModel compartido en todo el Grafo de Préstamo
@Composable
private fun sharedLoanVm(navController: NavController): LoanFlowViewModel {
    val parentEntry = remember(navController) {
        navController.getBackStackEntry(Route.LoanGraph.route)
    }
    return hiltViewModel(parentEntry)
}
