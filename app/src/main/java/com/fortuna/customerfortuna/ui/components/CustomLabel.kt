package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CustomLabel(
    title: String,
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    enabled: Boolean = true,
    isError: Boolean = false,
    errorMessage: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Default,
    maxLength: Int? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    shape: RoundedCornerShape = RoundedCornerShape(16.dp),
    helperText: String? = null,
    helperTextColor: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f), // Color por defecto
    cs: ColorScheme = MaterialTheme.colorScheme,

    focusColor: Color = cs.tertiary,

    trailingIcon: (@Composable () -> Unit)? = null
) {
    Column(modifier = modifier) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = cs.onSurface.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = value,
            onValueChange = { input ->
                val trimmed = if (maxLength != null) input.take(maxLength) else input
                onValueChange(trimmed)
            },
            placeholder = { Text(placeholder) },
            singleLine = true,
            enabled = enabled,
            isError = isError,
            trailingIcon = trailingIcon,
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType,
                imeAction = imeAction
            ),
            visualTransformation = visualTransformation,
            modifier = Modifier.fillMaxWidth(),
            shape = shape,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = cs.onSurface,
                unfocusedTextColor = cs.onSurface,
                disabledTextColor = cs.onSurface.copy(alpha = 0.38f),
                errorTextColor = cs.onSurface,

                focusedContainerColor = cs.surface,
                unfocusedContainerColor = cs.surface,
                disabledContainerColor = cs.surface,
                errorContainerColor = cs.surface,

                cursorColor = if (isError) cs.error else focusColor,
                focusedBorderColor = if (isError) cs.error else focusColor,
                unfocusedBorderColor = if (isError) cs.error.copy(alpha = 0.6f)
                else cs.onSurface.copy(alpha = 0.38f),
                disabledBorderColor = cs.onSurface.copy(alpha = 0.12f),
                errorBorderColor = cs.error
            ),
            supportingText = {
                when {
                    isError && !errorMessage.isNullOrBlank() -> {
                        Text(
                            text = errorMessage,
                            color = cs.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    !helperText.isNullOrBlank() -> {
                        Text(
                            text = helperText,
                            color = helperTextColor, // ✅ Usamos el color dinámico
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CustomLabelPreview() {
    MaterialTheme {
        CustomLabel(
            title = "Documento de identidad (DNI)",
            placeholder = "00000000",
            value = "",
            onValueChange = {},
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Done
        )
    }
}