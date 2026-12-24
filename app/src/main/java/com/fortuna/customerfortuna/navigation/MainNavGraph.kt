package com.fortuna.customerfortuna.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.fortuna.customerfortuna.features.main.home.HomeTabScreen
import com.fortuna.customerfortuna.features.main.home.HomeViewModel
import com.fortuna.customerfortuna.features.main.home.MisPrestamosDetailScreen
import com.fortuna.customerfortuna.features.main.home.MisPrestamosViewModel
import com.fortuna.customerfortuna.features.main.more.MoreTabScreen
import com.fortuna.customerfortuna.features.main.more.PaymentGuideScreen
import com.fortuna.customerfortuna.features.main.points.PointsTabScreen

@Composable
fun MainNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = BottomBarItem.Home.route
    ) {

        composable(BottomBarItem.Home.route) {

            val homeVm: HomeViewModel = hiltViewModel()
            val state by homeVm.uiState.collectAsState()
            val refreshDashboard = navController.currentBackStackEntry
                ?.savedStateHandle
                ?.getStateFlow("refresh_home_dashboard", false)
                ?.collectAsState()

            // Contexto para lanzar Intents web desde el Home
            val context = LocalContext.current

            val userId = "1" // TODO: reemplazar por DataStore/session

            LaunchedEffect(userId) {
                homeVm.fetchDashboard()
            }

            LaunchedEffect(refreshDashboard?.value) {
                if (refreshDashboard?.value == true) {
                    homeVm.fetchDashboard()
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("refresh_home_dashboard", false)
                }
            }

            HomeTabScreen(
                state = state,
                onGarantizarConPuntos = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://bankerito.com/auth/login"))
                    context.startActivity(intent)
                },
                onRecargarPuntos = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://bankerito.com/auth/login"))
                    context.startActivity(intent)
                },
                onVerMasPuntos = {
                    navController.navigate(BottomBarItem.Notifications.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onMisPrestamosClick = {
                    navController.navigate(Route.MisPrestamosDetail.route)
                },
                // NUEVO EVENTO: Navegar al flujo/tab de solicitar préstamo
                onSolicitarPrestamo = {
                    navController.navigate(BottomBarItem.Loan.route) {
                        // Evita duplicar el stack si el usuario presiona varias veces
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onRetry = { homeVm.fetchDashboard() }
            )
        }

        composable(Route.MisPrestamosDetail.route) {
            val detailVm: MisPrestamosViewModel = hiltViewModel()
            val detailState by detailVm.uiState.collectAsState()

            MisPrestamosDetailScreen(
                state = detailState,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(BottomBarItem.Loan.route) {
            // Aquí se pintará la pantalla de solicitud de préstamo cuando se implemente.
            // Si el flujo está en loanNavGraph(), podrías navegar a Route.LoanGraph.route en su lugar.
        }

        composable(BottomBarItem.Notifications.route) {
            val context = LocalContext.current

            PointsTabScreen(
                onRecargarPuntos = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://bankerito.com/auth/login"))
                    context.startActivity(intent)
                },
                onActualizarPlus = { /* TODO: Implementar Fortuna Plus */ }
            )
        }

        composable(BottomBarItem.Profile.route) {
            MoreTabScreen(
                onPayClick = { navController.navigate(Route.PaymentGuide.route) }
            )
        }

        composable(Route.PaymentGuide.route) {
            PaymentGuideScreen(
                onBack = { navController.popBackStack() }
            )
        }

        GuaranteeNavGraph(navController)

        loanNavGraph(navController)

        pointsRechargeNavGraph(navController)
    }
}