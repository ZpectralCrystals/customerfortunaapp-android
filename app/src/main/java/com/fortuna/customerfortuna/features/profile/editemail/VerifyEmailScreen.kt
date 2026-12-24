package com.fortuna.customerfortuna.features.profile.editemail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.OtpInputBoxes
import com.fortuna.core.utils.formatMmSs
import com.fortuna.core.utils.maskEmailLikeMock
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import kotlinx.coroutines.delay

@Composable
fun VerifyEmailScreen(
    email: String,
    onBack: () -> Unit,
    onVerified: () -> Unit,
    onResend: () -> Unit = {}
) {
    val cs = MaterialTheme.colorScheme

    var otp by rememberSaveable { mutableStateOf("") }
    val otpDigits = remember(otp) { otp.filter(Char::isDigit).take(6) }
    val isOtpComplete = otpDigits.length == 6

    var otpError by rememberSaveable { mutableStateOf<String?>(null) }
    val isError = !otpError.isNullOrBlank()

    var secondsLeft by rememberSaveable { mutableIntStateOf(190) }
    val canResend = secondsLeft <= 0

    LaunchedEffect(secondsLeft) {
        if (secondsLeft > 0) {
            delay(1000)
            secondsLeft -= 1
        }
    }

    val resendLabel =
        if (canResend) "Reenviar código" else "Reenviar código en ${formatMmSs(secondsLeft)}"

    Scaffold(
        containerColor = cs.background,
        topBar = {

            androidx.compose.foundation.layout.Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cs.background)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                CustomBackButton(
                    onClick = onBack,
                    modifier = Modifier.heightIn(min = 36.dp)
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
                text = "Verificación de correo",
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = cs.onBackground,
                lineHeight = 30.sp
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = "Se ha enviado un código a\n${maskEmailLikeMock(email)}",
                style = MaterialTheme.typography.bodyMedium,
                color = cs.onSurfaceVariant
            )

            Spacer(Modifier.height(26.dp))

            OtpInputBoxes(
                value = otpDigits,
                onValueChange = {
                    otp = it
                    if (isError) otpError = null
                },
                modifier = Modifier.fillMaxWidth(),
                length = 6,
                isError = isError,
                enabled = true,
                autoFocus = true
            )

            Spacer(Modifier.height(14.dp))

            if (isError) {
                Text(
                    text = otpError ?: "",
                    style = MaterialTheme.typography.bodySmall,
                    color = cs.error
                )
            }

            Spacer(Modifier.weight(1f))

            Column(modifier = Modifier.navigationBarsPadding()) {

                CustomButton(
                    label = "Guardar Cambios",
                    enabled = isOtpComplete,
                    onClick = {
                        if (!isOtpComplete) return@CustomButton

                        if (otpDigits != "123456") {
                            otpError = "Código incorrecto. Inténtalo de nuevo."
                            return@CustomButton
                        }

                        onVerified()
                    }
                )

                Spacer(Modifier.height(12.dp))

                OutlinedButton(
                    onClick = {
                        otp = ""
                        secondsLeft = 190
                        onResend()
                    },
                    enabled = canResend,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(28.dp)
                ) {
                    Text(resendLabel)
                }

                Spacer(Modifier.height(22.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VerifyEmailScreenPreview() {
    FortunaTheme {
        VerifyEmailScreen(
            email = "ejemplo@correo.com",
            onBack = {},
            onVerified = {},
            onResend = {}
        )
    }
}
