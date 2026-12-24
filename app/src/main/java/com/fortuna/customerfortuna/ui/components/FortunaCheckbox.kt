package com.fortuna.customerfortuna.ui.components

import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.fortuna.customerfortuna.utils.AppColors

@Composable
fun FortunaCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Checkbox(
        checked = checked,
        onCheckedChange = { if (enabled) onCheckedChange(it) },
        enabled = enabled,
        modifier = modifier,
        colors = CheckboxDefaults.colors(
            checkedColor = AppColors.Gray900,
            checkmarkColor = AppColors.Gray25,
            uncheckedColor = MaterialTheme.colorScheme.outline,
            disabledCheckedColor = AppColors.Gray900.copy(alpha = 0.38f),
            disabledUncheckedColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.38f),
            disabledIndeterminateColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.38f)
        )
    )
}
