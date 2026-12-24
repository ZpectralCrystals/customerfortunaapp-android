package com.fortuna.customerfortuna.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.fortuna.customerfortuna.utils.AppColors

val ColorScheme.promoBannerContainer: Color
    @Composable get() = AppColors.Brand200

val ColorScheme.promoBannerSubtitle: Color
    @Composable get() = onSurfaceVariant

val ColorScheme.promoBannerOutline: Color
    @Composable get() = onBackground
