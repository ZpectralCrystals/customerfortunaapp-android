
package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CustomButton(
    label: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    cs: ColorScheme = MaterialTheme.colorScheme,
    modifier: Modifier = Modifier
        .fillMaxWidth()
        .height(56.dp),
    trailingIcon: (@Composable () -> Unit)? = null,

    containerColor: Color? = null,
    contentColor: Color? = null,
) {

    val finalContainer = containerColor ?: cs.onSurface
    val finalContent = contentColor ?: cs.surface

    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = finalContainer,
            contentColor = finalContent,

            disabledContainerColor = finalContainer.copy(alpha = 0.12f),
            disabledContentColor = finalContainer.copy(alpha = 0.38f)
        )
    ) {

        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall
        )

        if (trailingIcon != null) {
            Spacer(Modifier.width(10.dp))
            trailingIcon()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CustomButtonPreviewDisabled() {
    MaterialTheme {
        CustomButton(
            label = "Siguiente",
            enabled = false,
            onClick = {}
        )
    }
}
