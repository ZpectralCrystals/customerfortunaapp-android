package com.fortuna.customerfortuna.features.auth.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.components.LegalCheckbox
import com.fortuna.customerfortuna.ui.components.SegmentedProgressBar
import com.fortuna.customerfortuna.ui.components.TermsAndConditionsDialog
import com.fortuna.customerfortuna.ui.components.rememberHtmlFromAssets
import com.fortuna.customerfortuna.ui.components.rememberTermsAndConditionsDialogController
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.stepActiveColor
import com.fortuna.customerfortuna.ui.theme.stepInactiveColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterEmailScreen(
    step: Int,
    totalSteps: Int,
    email: String,
    onEmailChange: (String) -> Unit,
    accepted: Boolean,
    onAcceptedChange: (Boolean) -> Unit,
    onBack: () -> Unit = {},
    onNext: (String) -> Unit = {}
) {
    val cs = MaterialTheme.colorScheme

    var touched by remember { mutableStateOf(false) }

    val trimmed = email.trim()
    val emailValid = remember(trimmed) { isValidEmail(trimmed) }

    val showHelper = touched && trimmed.isNotBlank() && !emailValid

    val context = LocalContext.current
    val termsHtml = rememberHtmlFromAssets(context, "terminos_condiciones.html")
    val privacyHtml = rememberHtmlFromAssets(context, "politica_privacidad.html")

    val dialogController = rememberTermsAndConditionsDialogController()

    val isFormValid = emailValid && accepted

    Scaffold(
        containerColor = cs.background,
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

                Spacer(Modifier.width(12.dp))

                SegmentedProgressBar(
                    modifier = Modifier.weight(1f),
                    step = step,
                    total = totalSteps,
                    active = stepActiveColor(),
                    inactive = stepInactiveColor()
                )

                Spacer(Modifier.width(12.dp))

                Text(
                    text = "$step/$totalSteps",
                    color = cs.onSurfaceVariant,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(26.dp))

            Text(
                text = "Ingresa tu correo de uso\npersonal",
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = cs.onBackground,
                lineHeight = 30.sp
            )

            Spacer(Modifier.height(18.dp))

            CustomLabel(
                title = "Correo electrónico",
                placeholder = "nombre@dominio.com",
                value = email,
                onValueChange = {
                    if (!touched) touched = true
                    onEmailChange(it)
                },
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,

                isError = false,
                errorMessage = null
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = if (showHelper) "Escribe un correo válido, como nombre@mail.com" else " ",
                style = MaterialTheme.typography.bodySmall,
                color = if (showHelper) cs.tertiary else cs.onSurfaceVariant
            )

            Spacer(Modifier.height(16.dp))

            LegalCheckbox(
                checked = accepted,
                onCheckedChange = onAcceptedChange,
                onPrivacyClick = {
                    dialogController.showHtml("Política de Privacidad", privacyHtml)
                },
                onTermsClick = {
                    dialogController.showHtml("Términos y Condiciones", termsHtml)
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.weight(1f))

            CustomButton(
                label = "Siguiente",
                enabled = isFormValid,
                onClick = { onNext(trimmed) },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Siguiente"
                    )
                }
            )

            Spacer(Modifier.height(22.dp))
        }

        TermsAndConditionsDialog(controller = dialogController)
    }
}

private fun isValidEmail(value: String): Boolean {
    val v = value.trim()
    if (v.isEmpty()) return false
    val parts = v.split("@")
    if (parts.size != 2) return false
    val (name, domain) = parts
    if (name.isBlank() || domain.isBlank()) return false
    if (!domain.contains(".")) return false
    if (domain.startsWith(".") || domain.endsWith(".")) return false
    return true
}

@Preview(showBackground = true)
@Composable
fun RegisterEmailScreenPreview() {
    FortunaTheme {
        RegisterEmailScreen(
            step = 1,
            totalSteps = 4,
            email = "demo@fortuna.com",
            onEmailChange = {},
            accepted = false,
            onAcceptedChange = {},
            onBack = {},
            onNext = {}
        )
    }
}