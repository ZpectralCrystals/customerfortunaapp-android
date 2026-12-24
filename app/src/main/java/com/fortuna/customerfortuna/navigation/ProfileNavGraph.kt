
package com.fortuna.customerfortuna.navigation

import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation

import com.fortuna.customerfortuna.features.profile.changepassword.ChangePasswordScreen
import com.fortuna.customerfortuna.features.profile.deleteaccount.DeleteAccountScreen
import com.fortuna.customerfortuna.features.profile.editemail.EditEmailScreen
import com.fortuna.customerfortuna.features.profile.editemail.VerifyEmailScreen
import com.fortuna.customerfortuna.features.profile.editphone.EditPhoneScreen
import com.fortuna.customerfortuna.features.profile.editphone.VerifyPhoneEditScreen
import com.fortuna.customerfortuna.features.profile.menu.MenuPerfilScreen
import com.fortuna.customerfortuna.features.profile.mydata.MyDataScreen
import com.fortuna.customerfortuna.features.profile.ProfileViewModel

import com.fortuna.customerfortuna.ui.components.FortunaSnack
import com.fortuna.customerfortuna.ui.components.FortunaSnackType
import com.fortuna.customerfortuna.ui.components.FortunaSnackbarHost
import com.fortuna.customerfortuna.ui.components.showFortunaSnack

fun NavGraphBuilder.profileNavGraph(
    navController: NavController
) {

    navigation(
        route = Route.Profile.route,
        startDestination = Route.ProfileMenu.route
    ) {

        composable(Route.ProfileMenu.route) {
            val profileEntry = remember(navController) {
                navController.getBackStackEntry(Route.Profile.route)
            }
            val profileVm: ProfileViewModel = hiltViewModel(profileEntry)
            val fullName by profileVm.fullName.collectAsState()
            val email by profileVm.email.collectAsState()

            val snackbarHostState = remember { SnackbarHostState() }

            val msg = navController.currentBackStackEntry
                ?.savedStateHandle
                ?.get<String>("PROFILE_MESSAGE")

            LaunchedEffect(msg) {
                if (!msg.isNullOrBlank()) {
                    snackbarHostState.showFortunaSnack(
                        FortunaSnack(msg, FortunaSnackType.SUCCESS)
                    )

                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.remove<String>("PROFILE_MESSAGE")
                }
            }

            Scaffold(
                snackbarHost = { FortunaSnackbarHost(hostState = snackbarHostState) }
            ) {
                MenuPerfilScreen(
                    userName = fullName,
                    userEmail = email,
                    onClose = { navController.popBackStack() },
                    onMisDatos = { navController.navigate(Route.ProfileMyData.route) },
                    onCambiarContrasena = { navController.navigate(Route.ProfileChangePassword.route) },
                    onEliminarCuenta = { navController.navigate(Route.ProfileDeleteAccount.route) },
                    onCerrarSesion = {
                        navController.navigate(Route.Auth.route) {
                            popUpTo(0) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }

        composable(Route.ProfileMyData.route) {
            val profileEntry = remember(navController) {
                navController.getBackStackEntry(Route.Profile.route)
            }
            val profileVm: ProfileViewModel = hiltViewModel(profileEntry)
            val fullName by profileVm.fullName.collectAsState()
            val email by profileVm.email.collectAsState()
            val phone by profileVm.phone.collectAsState()

            val snackbarHostState = remember { SnackbarHostState() }

            val msg = navController.currentBackStackEntry
                ?.savedStateHandle
                ?.get<String>("MYDATA_MESSAGE")

            LaunchedEffect(msg) {
                if (!msg.isNullOrBlank()) {
                    snackbarHostState.showFortunaSnack(
                        FortunaSnack(msg, FortunaSnackType.SUCCESS)
                    )
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.remove<String>("MYDATA_MESSAGE")
                }
            }

            Scaffold(
                snackbarHost = { FortunaSnackbarHost(hostState = snackbarHostState) }
            ) {
                MyDataScreen(
                    onBack = { navController.popBackStack() },
                    fullName = fullName,
                    email = email,
                    phone = phone,
                    onEditEmail = { navController.navigate(Route.ProfileEditEmail.route) },
                    onEditPhone = { navController.navigate(Route.ProfileEditPhone.route) }
                )
            }
        }

        composable(Route.ProfileEditEmail.route) {
            EditEmailScreen(
                onBack = { navController.popBackStack() },
                onNext = { newEmail ->

                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("NEW_EMAIL", newEmail)

                    navController.navigate(Route.ProfileVerifyEmail.route)
                }
            )
        }

        composable(Route.ProfileVerifyEmail.route) {

            val email = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<String>("NEW_EMAIL")
                ?: "correo@ejemplo.com"

            VerifyEmailScreen(
                email = email,
                onBack = { navController.popBackStack() },
                onVerified = {

                    navController.getBackStackEntry(Route.ProfileMyData.route)
                        .savedStateHandle
                       

                    navController.popBackStack(Route.ProfileMyData.route, inclusive = false)
                },
                onResend = { /* TODO: Implementar reenvío */ }
            )
        }

        composable(Route.ProfileEditPhone.route) {
            EditPhoneScreen(
                onBack = { navController.popBackStack() },
                onNext = { newPhoneDigits ->

                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("NEW_PHONE", newPhoneDigits)

                    navController.navigate(Route.ProfileVerifyPhone.route)
                }
            )
        }

        composable(Route.ProfileVerifyPhone.route) {

            val phoneDigits = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<String>("NEW_PHONE")
                ?: "999999999"

            VerifyPhoneEditScreen(
                phoneDigits = phoneDigits,
                onBack = { navController.popBackStack() },
                onVerified = {

                    navController.getBackStackEntry(Route.ProfileMyData.route)
                        .savedStateHandle
                        .set("MYDATA_MESSAGE", "Se han guardado los cambios")

                    navController.popBackStack(Route.ProfileMyData.route, inclusive = false)
                },
                onResend = { /* TODO: Implementar reenvío */ }
            )
        }

        composable(Route.ProfileChangePassword.route) {
            ChangePasswordScreen(
                onBack = { navController.popBackStack() },
                onSaved = {

                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("PROFILE_MESSAGE", "Se han guardado los cambios")

                    navController.popBackStack()
                }
            )
        }

        composable(Route.ProfileDeleteAccount.route) {
            DeleteAccountScreen(
                onCancel = { navController.popBackStack() },
                onDeleted = {
                    navController.navigate(Route.Login.route) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }

                    runCatching {
                        navController.getBackStackEntry(Route.Login.route)
                            .savedStateHandle
                            .set(Route.Login.MESSAGE_ARG, "Se ha eliminado la cuenta correctamente")
                    }
                }
            )
        }

    }
}
