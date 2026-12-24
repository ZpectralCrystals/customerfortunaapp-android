package com.fortuna.customerfortuna.features.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fortuna.customerfortuna.navigation.MainNavGraph
import com.fortuna.customerfortuna.navigation.Route
import com.fortuna.customerfortuna.ui.components.AppBottomBar
import com.fortuna.customerfortuna.ui.components.AppTopBar

@Composable
fun MainScreen(rootNavController: NavHostController) {
    val navController = rememberNavController()
    val mainViewModel: MainViewModel = hiltViewModel()
    val userName by mainViewModel.userName.collectAsState()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val currentRoute = currentDestination?.route.orEmpty()

    val isGuaranteeFlow = currentRoute.startsWith(Route.GuaranteeGraph.route)

    val isLoanFullScreenFlow =
        currentRoute == Route.LoanLaborValidation.route ||
                currentRoute.startsWith("loan/steps") ||
                currentRoute.startsWith("loan/success")
    val isPaymentGuide = currentRoute == Route.PaymentGuide.route

    val showBottomBar = !(isGuaranteeFlow || isLoanFullScreenFlow)
    val showTopBar = showBottomBar && !isPaymentGuide
    val showWelcome = currentRoute == Route.Home.route

    Scaffold(
        topBar = {
            if (showTopBar) {
                AppTopBar(
                    userName = userName,
                    showWelcome = showWelcome,
                    onMenuClick = { /* TODO */ },
                    onProfileClick = { rootNavController.navigate(Route.Profile.route) }
                )
            }
        },
        bottomBar = {
            if (showBottomBar) {
                AppBottomBar(
                    currentDestination = currentDestination,
                    onItemSelected = { item ->
                        val isInLoanFlow = currentRoute.startsWith(Route.LoanGraph.route)
                        val leavingLoanFlow = isInLoanFlow && item.route != Route.LoanGraph.route
                        val openingLoanFlow = item.route == Route.LoanGraph.route

                        navController.navigate(item.route) {
                            launchSingleTop = true

                            restoreState = !openingLoanFlow
                            popUpTo(navController.graph.startDestinationId) {

                                saveState = !leavingLoanFlow
                            }
                        }
                    }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            MainNavGraph(navController = navController)
        }
    }
}
