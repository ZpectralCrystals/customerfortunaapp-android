package com.fortuna.customerfortuna.features.profile.changepassword

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.PasswordChangeForm
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun ChangePasswordScreen(
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var newPassword by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(10.dp))

        CustomBackButton(
            onClick = onBack,
            label = "Atrás"
        )

        Spacer(Modifier.height(26.dp))

        PasswordChangeForm(
            title = "Cambiar contraseña",
            subtitle = "Ingresa tu nueva contraseña",
            submitLabel = "Guardar Cambios",
            newPassword = newPassword,
            onNewPasswordChange = { newPassword = it },
            confirmPassword = confirmPassword,
            onConfirmPasswordChange = { confirmPassword = it },
            onSubmit = onSaved
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ChangePasswordScreenPreview() {
    FortunaTheme {
        ChangePasswordScreen(
            onBack = {},
            onSaved = {}
        )
    }
}
