package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun CustomOutlinedButton(
    label: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    cs: ColorScheme = MaterialTheme.colorScheme,
    modifier: Modifier = Modifier
        .fillMaxWidth()
        .height(56.dp)
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = cs.onBackground,
            disabledContentColor = cs.onSurfaceVariant
        ),
        border = BorderStroke(
            1.dp,
            if (enabled) cs.outline else cs.outline.copy(alpha = 0.35f)
        )
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall
        )
    }
}
@Preview(name = "Custom Outlined Button", showBackground = true)
@Composable
fun CustomOutlinedButtonPreview() {
    FortunaTheme {
        Column(modifier = Modifier.padding(16.dp)) {

            CustomOutlinedButton(
                label = "Soy un Botón",
                onClick = {}
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomOutlinedButton(
                label = "Estoy Deshabilitado",
                onClick = {},
                enabled = false
            )
        }
    }
}
