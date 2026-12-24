package com.fortuna.customerfortuna.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.fortuna.customerfortuna.features.guarantee.GuaranteeViewModel
import com.fortuna.customerfortuna.features.guarantee.screens.GuaranteeAddBankAccountScreen
import com.fortuna.customerfortuna.features.guarantee.screens.GuaranteeAmountScreen
import com.fortuna.customerfortuna.features.guarantee.screens.GuaranteeLoanDetailsScreen
import com.fortuna.customerfortuna.features.guarantee.screens.GuaranteeSuccessScreen

private const val ENABLE_GUARANTEE_ADD_BANK_STEP = false

fun NavGraphBuilder.GuaranteeNavGraph(navController: NavController) {
    navigation(
        startDestination = Route.GuaranteeAmount.route,
        route = Route.GuaranteeGraph.route
    ) {

        composable(Route.GuaranteeAmount.route) { backStackEntry ->

            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Route.GuaranteeGraph.route)
            }
            val vm: GuaranteeViewModel = hiltViewModel(parentEntry)
            val state by vm.uiState.collectAsState()

            LaunchedEffect(Unit) {
                vm.setStep(1)
                vm.loadAmountStepData()
            }

            GuaranteeAmountScreen(
                onBack = { navController.popBackStack() },

                onGoRecharge = {
                    navController.navigate(Route.PointsRechargeGraph.route) {
                        launchSingleTop = true

                        popUpTo(Route.GuaranteeGraph.route) { inclusive = true }
                    }
                },

                state = state,
                onAmountChange = vm::onAmountChange,

                onConfirmClick = {
                    vm.onConfirmClick { amountInt ->
                        vm.goToStep2()
                        navController.navigate("${Route.GuaranteeLoanDetails.route}/$amountInt")
                    }
                }
            )
        }

        composable(
            route = "${Route.GuaranteeLoanDetails.route}/{amount}",
            arguments = listOf(navArgument("amount") { type = NavType.IntType })
        ) { backStackEntry ->

            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Route.GuaranteeGraph.route)
            }
            val vm: GuaranteeViewModel = hiltViewModel(parentEntry)
            val state by vm.uiState.collectAsState()

            LaunchedEffect(Unit) { vm.setStep(2) }

            GuaranteeLoanDetailsScreen(
                state = state,
                onBack = { navController.popBackStack() },

                onInstallmentsChange = vm::onInstallmentsChange,
                onPayDayChange = vm::onPayDayChange,

                onConfirm = {
                    if (!state.showSummary) {
                        vm.evaluateLoanDetails()
                    } else {
                        vm.confirmGuarantee {
                            vm.goToStep3()

                            val nextRoute = if (ENABLE_GUARANTEE_ADD_BANK_STEP) {
                                Route.GuaranteeAddBankAccount.route
                            } else {
                                Route.GuaranteeSuccess.route
                            }
                            navController.navigate(nextRoute)
                        }
                    }
                },
                onDismissError = vm::closeErrorDialog
            )
        }

        composable(Route.GuaranteeAddBankAccount.route) { backStackEntry ->

            if (!ENABLE_GUARANTEE_ADD_BANK_STEP) {
                LaunchedEffect(Unit) {
                    navController.navigate(Route.GuaranteeSuccess.route) {
                        popUpTo(Route.GuaranteeAddBankAccount.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
                return@composable
            }

            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Route.GuaranteeGraph.route)
            }
            val vm: GuaranteeViewModel = hiltViewModel(parentEntry)
            val state by vm.uiState.collectAsState()

            LaunchedEffect(Unit) { vm.setStep(3) }

            GuaranteeAddBankAccountScreen(
                state = state,
                onBack = { navController.popBackStack() },

                onHolderNameChange = vm::onHolderNameChange,
                onBankSelected = vm::onBankSelected,
                onOtherBankChange = vm::onOtherBankChange,
                onAccountNumberChange = vm::onAccountNumberChange,
                onCciChange = vm::onCciChange,

                onContinue = {
                    navController.navigate(Route.GuaranteeSuccess.route)
                }
            )
        }

        composable(Route.GuaranteeSuccess.route) { backStackEntry ->

            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Route.GuaranteeGraph.route)
            }
            val vm: GuaranteeViewModel = hiltViewModel(parentEntry)
            val state by vm.uiState.collectAsState()

            LaunchedEffect(Unit) { vm.setStep(3) }

            GuaranteeSuccessScreen(
                state = state,
                onGoHome = {
                    navController.navigate(BottomBarItem.Home.route) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
