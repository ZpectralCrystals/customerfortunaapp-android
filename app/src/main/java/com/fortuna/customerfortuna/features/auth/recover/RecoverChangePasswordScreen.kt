package com.fortuna.customerfortuna.features.auth.recover

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.components.PasswordChangedDialog
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecoverChangePasswordScreen(
    password: String,
    confirmPassword: String,
    isLoading: Boolean = false,
    errorMessage: String? = null,

    // ✅ NEW: success flag controlled by ViewModel
    showPasswordChangedDialog: Boolean = false,

    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onBack: () -> Unit,
    onClearError: () -> Unit = {},

    // ✅ when user presses "Guardar Cambios"
    onSave: () -> Unit,

    // ✅ dialog actions
    onGoToLogin: () -> Unit,
    onDismissPasswordChangedDialog: () -> Unit = {}
) {
    val cs = MaterialTheme.colorScheme
    val snackbarHostState = remember { SnackbarHostState() }

    var showPassword by remember { mutableStateOf(false) }
    var showConfirm by remember { mutableStateOf(false) }

    // ✅ SUCCESS DIALOG
    PasswordChangedDialog(
        visible = showPasswordChangedDialog,
        onGoHome = onGoToLogin,
        onDismiss = onDismissPasswordChangedDialog,
        dismissOnBackPress = false,
        dismissOnClickOutside = false
    )

    val hasMinLen = password.length >= 8
    val hasUpper = password.any { it.isUpperCase() }
    val hasDigit = password.any { it.isDigit() }

    val passwordError: String? = when {
        password.isEmpty() -> null
        !hasMinLen -> "La contraseña debe tener al menos 8 caracteres."
        !(hasUpper && hasDigit) -> "Incluye al menos una mayúscula y un número."
        else -> null
    }

    val confirmError: String? = when {
        confirmPassword.isEmpty() -> null
        confirmPassword != password -> "Las contraseñas no coinciden."
        else -> null
    }

    val isValid = password.isNotBlank() &&
            confirmPassword.isNotBlank() &&
            passwordError == null &&
            confirmError == null &&
            !isLoading &&
            !showPasswordChangedDialog // ✅ prevent re-saving when dialog is shown

    // Show error in snackbar
    LaunchedEffect(errorMessage) {
        errorMessage?.let { error ->
            snackbarHostState.showSnackbar(error)
            onClearError()
        }
    }

    Scaffold(
        containerColor = cs.background,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = cs.error,
                    contentColor = cs.onError
                )
            }
        },
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cs.background)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CustomBackButton(
                    onClick = onBack,
                    modifier = Modifier.heightIn(min = 36.dp)
                )
            }
        }
    ) { inner ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(inner)
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(Modifier.height(26.dp))

                Text(
                    text = "Cambiar contraseña",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = cs.onBackground,
                    lineHeight = 30.sp
                )

                Spacer(Modifier.height(10.dp))

                Text(
                    text = "Ingresa tu nueva contraseña",
                    style = MaterialTheme.typography.bodyMedium,
                    color = cs.onSurfaceVariant
                )

                Spacer(Modifier.height(18.dp))

                PasswordFieldUsingCustomLabel(
                    title = "Ingresa tu contraseña",
                    value = password,
                    onValueChange = onPasswordChange,
                    show = showPassword,
                    onToggleShow = { showPassword = !showPassword },
                    isError = passwordError != null,
                    errorMessage = passwordError,
                    enabled = !isLoading && !showPasswordChangedDialog
                )

                Spacer(Modifier.height(12.dp))

                PasswordFieldUsingCustomLabel(
                    title = "Confirma tu contraseña",
                    value = confirmPassword,
                    onValueChange = onConfirmPasswordChange,
                    show = showConfirm,
                    onToggleShow = { showConfirm = !showConfirm },
                    isError = confirmError != null,
                    errorMessage = confirmError,
                    enabled = !isLoading && !showPasswordChangedDialog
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

                Spacer(Modifier.weight(1f))

                CustomButton(
                    label = if (isLoading) "Guardando..." else "Guardar Cambios",
                    enabled = isValid,
                    onClick = onSave
                )

                Spacer(Modifier.height(22.dp))
            }

            // Loading overlay
            if (isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(cs.background.copy(alpha = 0.7f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = cs.primary)
                }
            }
        }
    }
}

@Composable
private fun PasswordFieldUsingCustomLabel(
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    show: Boolean,
    onToggleShow: () -> Unit,
    isError: Boolean,
    errorMessage: String?,
    enabled: Boolean = true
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
            IconButton(onClick = onToggleShow, enabled = enabled) {
                Icon(
                    imageVector = if (show) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                    contentDescription = null,
                    tint = cs.onSurfaceVariant
                )
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun RecoverChangePasswordScreenPreview() {
    FortunaTheme {
        RecoverChangePasswordScreen(
            password = "",
            confirmPassword = "",
            isLoading = false,
            errorMessage = null,
            showPasswordChangedDialog = true,
            onPasswordChange = {},
            onConfirmPasswordChange = {},
            onBack = {},
            onSave = {},
            onGoToLogin = {}
        )
    }
}
