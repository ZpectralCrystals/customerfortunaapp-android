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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.components.SegmentedProgressBar
import com.fortuna.customerfortuna.ui.theme.stepActiveColor
import com.fortuna.customerfortuna.ui.theme.stepInactiveColor
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterPhoneScreen(
    step: Int,
    totalSteps: Int,
    onBack: () -> Unit,
    onNext: (String) -> Unit,
    phone: String,
    onPhoneChange: (String) -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val onlyDigits = phone.filter { it.isDigit() }.take(9)
    val isValidPhone = remember(onlyDigits) { onlyDigits.length == 9 }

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
                text = "Ingresa tu número de celular",
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = cs.onBackground,
                lineHeight = 30.sp
            )

            Spacer(Modifier.height(18.dp))

            CustomLabel(
                title = "Celular",
                placeholder = "999999999",
                value = phone,
                onValueChange = { newValue ->
                    onPhoneChange(newValue.filter { it.isDigit() }.take(9))
                },
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done,
                isError = false,
                errorMessage = null,
                maxLength = 9
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Solo números, sin espacios ni símbolos",
                style = MaterialTheme.typography.bodySmall,
                color = cs.tertiary
            )

            Spacer(Modifier.weight(1f))

            CustomButton(
                label = "Siguiente",
                enabled = isValidPhone,
                onClick = { onNext(onlyDigits) },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Siguiente"
                    )
                }
            )

            Spacer(Modifier.height(22.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterPhoneScreenPreview() {
    FortunaTheme {
        RegisterPhoneScreen(
            step = 3,
            totalSteps = 5,
            onBack = {},
            onNext = {},
            phone = "987654321",
            onPhoneChange = {}
        )
    }
}