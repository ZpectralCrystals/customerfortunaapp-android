package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun PasswordChangeForm(
    title: String,
    subtitle: String? = null,
    submitLabel: String,

    newPassword: String,
    onNewPasswordChange: (String) -> Unit,
    confirmPassword: String,
    onConfirmPasswordChange: (String) -> Unit,

    onSubmit: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    var showNew by remember { mutableStateOf(false) }
    var showConfirm by remember { mutableStateOf(false) }

    val newNorm = newPassword.trim()
    val confirmNorm = confirmPassword.trim()

    val hasMinLen = newNorm.length >= 8
    val hasUpper = newNorm.any { it.isUpperCase() }
    val hasDigit = newNorm.any { it.isDigit() }
    val hasLetter = newNorm.any { it.isLetter() }

    val newPasswordError: String? = when {
        newPassword.isBlank() -> null
        !hasMinLen -> "La contraseña debe tener al menos 8 caracteres."
        !hasLetter -> "Incluye al menos una letra."
        !(hasUpper && hasDigit) -> "Incluye al menos una mayúscula y un número."
        else -> null
    }

    val confirmError: String? = when {
        confirmPassword.isBlank() -> null
        confirmNorm != newNorm -> "Las contraseñas no coinciden."
        else -> null
    }

    val isValid =
        newNorm.isNotBlank() &&
                confirmNorm.isNotBlank() &&
                newPasswordError == null &&
                confirmError == null

    Text(
        text = title,
        style = MaterialTheme.typography.headlineSmall,
        color = cs.onBackground
    )

    if (!subtitle.isNullOrBlank()) {
        Spacer(Modifier.height(10.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = cs.onSurfaceVariant
        )
    }

    Spacer(Modifier.height(18.dp))

    PasswordFieldUsingCustomLabel(
        title = "Ingresa tu contraseña",
        value = newPassword,

        onValueChange = { onNewPasswordChange(it.filterNot { ch -> ch.isWhitespace() }) },
        show = showNew,
        onToggleShow = { showNew = !showNew },
        isError = newPasswordError != null,
        errorMessage = newPasswordError
    )

    Spacer(Modifier.height(12.dp))

    PasswordFieldUsingCustomLabel(
        title = "Confirma tu contraseña",
        value = confirmPassword,
        onValueChange = { onConfirmPasswordChange(it.filterNot { ch -> ch.isWhitespace() }) },
        show = showConfirm,
        onToggleShow = { showConfirm = !showConfirm },
        isError = confirmError != null,
        errorMessage = confirmError
    )

    Spacer(Modifier.height(10.dp))

    Text(
        text = "• Mínimo 8 caracteres, con letras y números.",
        style = MaterialTheme.typography.bodySmall,
        color = cs.onSurfaceVariant
    )
    Text(
        text = "• Debe incluir al menos una mayúscula y un número.",
        style = MaterialTheme.typography.bodySmall,
        color = cs.onSurfaceVariant
    )

    Spacer(Modifier.height(22.dp))

    CustomButton(
        label = submitLabel,
        enabled = isValid,
        onClick = {
            if (!isValid) return@CustomButton
            onSubmit()
        }
    )
}

@Composable
private fun PasswordFieldUsingCustomLabel(
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    show: Boolean,
    onToggleShow: () -> Unit,
    isError: Boolean,
    errorMessage: String?
) {
    val cs = MaterialTheme.colorScheme

    CustomLabel(
        title = title,
        placeholder = "********",
        value = value,
        onValueChange = onValueChange,
        isError = isError,
        errorMessage = errorMessage,
        visualTransformation = if (show) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            IconButton(onClick = onToggleShow) {
                Icon(
                    imageVector = if (show) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                    contentDescription = null,
                    tint = cs.onSurfaceVariant
                )
            }
        }
    )
}
