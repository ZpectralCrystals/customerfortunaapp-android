package com.fortuna.customerfortuna.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.fortuna.customerfortuna.features.main.points.PointsRechargeViewModel
import com.fortuna.customerfortuna.features.main.points.screens.PointsRechargeAmountScreen
import com.fortuna.customerfortuna.features.main.points.screens.PointsRechargeStep2Screen

fun NavGraphBuilder.pointsRechargeNavGraph(
    navController: NavHostController
) {
    navigation(
        route = Route.PointsRechargeGraph.route,
        startDestination = Route.PointsRechargeAmount.route
    ) {

        composable(Route.PointsRechargeAmount.route) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Route.PointsRechargeGraph.route)
            }
            val vm: PointsRechargeViewModel = hiltViewModel(parentEntry)

            val state by vm.uiState.collectAsState()
            val payState by vm.payState.collectAsState()

            // 1. Obtenemos el contexto para lanzar el navegador web
            val context = LocalContext.current

            LaunchedEffect(payState) {
                if (payState != null) {
                    navController.navigate(Route.PointsRechargeStep2.route)
                }
            }

            PointsRechargeAmountScreen(
                onBack = {
                    vm.resetFlow()
                    navController.popBackStack()
                },
                onCancel = {
                    vm.resetFlow()
                    navController.popBackStack()
                },
                onConfirmClick = {
                    // 2. Comentamos la ejecución del flujo interno
                    // vm.confirmRecharge()

                    // 3. Lanzamos el intent a la web externa
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://bankerito.com/auth/login"))
                    context.startActivity(intent)
                },
                state = state,
                onAmountChange = vm::onAmountChange,
                onDismissError = vm::closeErrorDialog
            )
        }

        composable(Route.PointsRechargeStep2.route) { backStackEntry ->

            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Route.PointsRechargeGraph.route)
            }
            val vm: PointsRechargeViewModel = hiltViewModel(parentEntry)

            val payState by vm.payState.collectAsState()

            val safePayState = payState
            if (safePayState == null) {
                navController.popBackStack(Route.PointsRechargeAmount.route, inclusive = false)
                return@composable
            }

            PointsRechargeStep2Screen(
                onBack = { navController.popBackStack() },
                onSendReceipt = null,
                onGoHome = {
                    vm.resetFlow()
                    navController.popBackStack(BottomBarItem.Home.route, inclusive = false)
                },
                state = safePayState
            )
        }
    }
}