
package com.fortuna.customerfortuna.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fortuna.customerfortuna.features.main.MainScreen

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.Auth.route
    ) {

        authNavGraph(navController = navController)

        composable(Route.Main.route) {

            MainScreen(rootNavController = navController)
        }

        profileNavGraph(navController = navController)
    }
}
