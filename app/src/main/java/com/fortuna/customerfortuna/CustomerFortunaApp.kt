package com.fortuna.customerfortuna

import androidx.compose.runtime.Composable
import com.fortuna.customerfortuna.navigation.AppNavHost
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.ThemeMode

@Composable
fun CustomerFortunaApp() {

    FortunaTheme(mode = ThemeMode.LIGHT) {
        AppNavHost()
    }
}