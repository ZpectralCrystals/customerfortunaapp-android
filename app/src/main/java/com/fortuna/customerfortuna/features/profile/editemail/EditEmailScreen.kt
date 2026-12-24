package com.fortuna.customerfortuna.features.profile.editemail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun EditEmailScreen(
    onBack: () -> Unit,
    onNext: (newEmail: String) -> Unit
) {
    val cs = MaterialTheme.colorScheme

    var email by rememberSaveable { mutableStateOf("") }

    val emailTrim = email.trim()
    val isEmailValid = remember(emailTrim) {
        emailTrim.isNotBlank() &&
                emailTrim.contains("@") &&
                emailTrim.contains(".") &&
                !emailTrim.contains(" ")
    }

    val emailError: String? = when {
        email.isBlank() -> null
        isEmailValid -> null
        else -> "Ingresa un correo válido."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(10.dp))

        CustomBackButton(onClick = onBack, label = "Atrás")

        Spacer(Modifier.height(26.dp))

        Text(
            text = "Ingresa tu nuevo correo",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = cs.onBackground
        )

        Spacer(Modifier.height(18.dp))

        CustomLabel(
            title = "Correo electrónico",
            placeholder = "Escribe el correo electrónico",
            value = email,
            onValueChange = { email = it },
            isError = emailError != null,
            errorMessage = emailError
        )

        Spacer(Modifier.weight(1f))

        CustomButton(
            label = "Siguiente  →",
            enabled = isEmailValid,
            onClick = {
                if (!isEmailValid) return@CustomButton
                onNext(emailTrim)
            }
        )

        Spacer(Modifier.height(18.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun EditEmailScreenPreview() {
    FortunaTheme {
        EditEmailScreen(
            onBack = {},
            onNext = {}
        )
    }
}
