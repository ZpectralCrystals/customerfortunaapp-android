package com.fortuna.customerfortuna.features.auth.recover

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.OtpInputBoxes
import com.fortuna.customerfortuna.ui.core.OtpError
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecoverOtpScreen(
    phoneMasked: String,
    error: OtpError = OtpError.None,
    isLoading: Boolean = false,
    onClearError: () -> Unit = {},
    onBack: () -> Unit,
    onNext: (otp: String) -> Unit,
    onResend: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    var otp by rememberSaveable { mutableStateOf("") }
    val otpDigits = remember(otp) { otp.filter(Char::isDigit).take(6) }

    val isOtpComplete by remember(otpDigits) {
        derivedStateOf { otpDigits.length == 6 }
    }

    val isError = error != OtpError.None

    var secondsLeft by rememberSaveable { mutableStateOf(190) }
    val canResend by remember(secondsLeft) { derivedStateOf { secondsLeft <= 0 } }

    LaunchedEffect(secondsLeft) {
        if (secondsLeft > 0) {
            delay(1000)
            secondsLeft -= 1
        }
    }

    val resendLabel = remember(secondsLeft, canResend) {
        if (canResend) "Reenviar SMS"
        else "Reenviar SMS en ${formatTimer(secondsLeft)}"
    }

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
                    text = "Verificación de tu celular",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = cs.onBackground,
                    lineHeight = 30.sp
                )

                Spacer(Modifier.height(10.dp))

                Text(
                    text = "Se ha enviado un código a su celular $phoneMasked",
                    style = MaterialTheme.typography.bodyMedium,
                    color = cs.onSurfaceVariant
                )

                Spacer(Modifier.height(26.dp))

                OtpInputBoxes(
                    value = otpDigits,
                    onValueChange = { otp = it },
                    modifier = Modifier.fillMaxWidth(),
                    length = 6,
                    isError = isError,
                    enabled = !isLoading,
                    autoFocus = true,
                    clearFocusOnComplete = true,
                    onUserInput = {
                        if (isError) onClearError()
                    }
                )

                Spacer(Modifier.height(14.dp))

                if (isError) {
                    Text(
                        text = when (error) {
                            OtpError.Incorrect ->
                                "Código incorrecto. Verifica los números e ingrésalos de nuevo."

                            OtpError.Expired ->
                                "Este código ya no es válido. Pide un nuevo SMS."

                            else -> ""
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = cs.error
                    )
                } else {
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Spacer(Modifier.weight(1f))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                ) {
                    CustomButton(
                        label = if (isLoading) "Verificando..." else "Siguiente",
                        enabled = isOtpComplete && !isLoading,
                        onClick = { onNext(otpDigits) },
                        trailingIcon = if (!isLoading) {
                            {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = "Siguiente"
                                )
                            }
                        } else null
                    )

                    Spacer(Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = {
                            otp = ""
                            secondsLeft = 190
                            onResend()
                        },
                        enabled = canResend && !isLoading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(28.dp),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = cs.background,
                            contentColor = cs.onBackground,
                            disabledContainerColor = cs.background,
                            disabledContentColor = cs.onSurface.copy(alpha = 0.38f)
                        )
                    ) {
                        Text(resendLabel, style = MaterialTheme.typography.titleSmall)
                    }

                    Spacer(Modifier.height(22.dp))
                }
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

private fun formatTimer(totalSeconds: Int): String {
    val m = totalSeconds / 60
    val s = totalSeconds % 60
    val ss = if (s < 10) "0$s" else "$s"
    return "$m:$ss"
}

@Preview(showBackground = true)
@Composable
fun RecoverOtpScreenPreview() {
    FortunaTheme {
        RecoverOtpScreen(
            phoneMasked = "987 *** 321",
            onBack = {},
            onNext = {},
            onResend = {}
        )
    }
}
