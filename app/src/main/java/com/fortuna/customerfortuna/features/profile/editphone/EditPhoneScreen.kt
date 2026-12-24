package com.fortuna.customerfortuna.features.profile.editphone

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
fun EditPhoneScreen(
    onBack: () -> Unit,
    onNext: (newPhone: String) -> Unit
) {
    val cs = MaterialTheme.colorScheme

    var phone by rememberSaveable { mutableStateOf("") }

    val digits = remember(phone) { phone.filter(Char::isDigit).take(9) }

    val isValid = digits.length == 9

    val error: String? = when {
        phone.isBlank() -> null
        isValid -> null
        else -> "Ingresa un número válido de 9 dígitos."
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
            text = "Ingresa tu número de celular",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = cs.onBackground
        )

        Spacer(Modifier.height(18.dp))

        CustomLabel(
            title = "Celular",
            placeholder = "Escribe el celular",
            value = phone,
            onValueChange = { phone = it },
            isError = error != null,
            errorMessage = error,
            keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
        )

        Spacer(Modifier.weight(1f))

        CustomButton(
            label = "Siguiente  →",
            enabled = isValid,
            onClick = {
                if (!isValid) return@CustomButton
                onNext(digits)
            }
        )

        Spacer(Modifier.height(18.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun EditPhoneScreenPreview() {
    FortunaTheme {
        EditPhoneScreen(
            onBack = {},
            onNext = {}
        )
    }
}
