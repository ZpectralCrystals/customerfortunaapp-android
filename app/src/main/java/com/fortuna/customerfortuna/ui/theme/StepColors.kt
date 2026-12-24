package com.fortuna.customerfortuna.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.fortuna.customerfortuna.utils.AppColors

@Composable
fun stepActiveColor(): Color = AppColors.Success500

@Composable
fun stepInactiveColor(): Color = MaterialTheme.colorScheme.outlineVariant
