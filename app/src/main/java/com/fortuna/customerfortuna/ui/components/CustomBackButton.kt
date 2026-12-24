package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun CustomBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Atrás",
    cs: ColorScheme = MaterialTheme.colorScheme,
    enabled: Boolean = true
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier

            .heightIn(min = 36.dp),
        shape = RoundedCornerShape(24.dp),

        border = BorderStroke(
            width = 1.dp,
            color = if (enabled) cs.outline else cs.onSurface.copy(alpha = 0.12f)
        ),

        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = cs.background,
            contentColor = cs.onBackground,
            disabledContainerColor = cs.background,
            disabledContentColor = cs.onSurface.copy(alpha = 0.38f)
        ),

        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = label,
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CustomBackButtonPreview() {
    FortunaTheme {
        CustomBackButton(onClick = {})
    }
}
