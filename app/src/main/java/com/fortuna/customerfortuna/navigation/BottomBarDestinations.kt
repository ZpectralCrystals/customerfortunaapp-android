package com.fortuna.customerfortuna.navigation

import androidx.annotation.DrawableRes
import com.fortuna.customerfortuna.R

sealed class BottomBarItem(
    val route: String,
    val title: String,
    @DrawableRes val iconDefault: Int,
    @DrawableRes val iconSelected: Int
) {
    object Home : BottomBarItem(
        route = "home",
        title = "Inicio",
        iconDefault = R.drawable.ic_home_default,
        iconSelected = R.drawable.ic_home_select
    )

    object Loan : BottomBarItem(
        route = Route.LoanGraph.route,
        title = "Solicitar préstamo",
        iconDefault = R.drawable.ic_loan_default,
        iconSelected = R.drawable.ic_loan_select
    )

    object Notifications : BottomBarItem(
        route = "notifications",
        title = "Fortuna Puntos",
        iconDefault = R.drawable.ic_points_default,
        iconSelected = R.drawable.ic_points_select
    )

    object Profile : BottomBarItem(
        route = "profile",
        title = "Más",
        iconDefault = R.drawable.ic_more_default,
        iconSelected = R.drawable.ic_more_select
    )
}

val bottomBarItems = listOf(
    BottomBarItem.Home,
    BottomBarItem.Loan,
    BottomBarItem.Notifications,
    BottomBarItem.Profile
)
