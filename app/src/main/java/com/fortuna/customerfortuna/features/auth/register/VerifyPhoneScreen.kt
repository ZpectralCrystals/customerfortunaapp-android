package com.fortuna.customerfortuna.features.auth.register

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.OtpInputBoxes
import com.fortuna.customerfortuna.ui.components.SegmentedProgressBar
import com.fortuna.customerfortuna.ui.core.OtpError
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.stepActiveColor
import com.fortuna.customerfortuna.ui.theme.stepInactiveColor
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.google.android.gms.common.api.CommonStatusCodes
import com.google.android.gms.common.api.Status
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerifyPhoneScreen(
    step: Int,
    totalSteps: Int,
    phoneMasked: String,
    onBack: () -> Unit,
    onNext: (otp: String) -> Unit,
    viewModel: RegisterViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    val state by viewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    // Timer local
    var secondsLeft by rememberSaveable { mutableStateOf(190) }
    var isResending by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(secondsLeft) {
        if (secondsLeft > 0) {
            delay(1000)
            secondsLeft -= 1
        }
    }

    // ========================================================================
    // ✅ CORRECCIÓN: Launcher para abrir el Pop-Up de "Permitir" de Google
    // ========================================================================
    val smsConsentLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode != Activity.RESULT_OK || result.data == null) {
            scope.launch {
                snackbarHostState.showSnackbar("No se pudo completar la lectura automática del SMS.")
            }
            return@rememberLauncherForActivityResult
        }

        // 2. Aquí llega el mensaje DESPUÉS de que el usuario da "Permitir"
        val message = result.data?.getStringExtra(SmsRetriever.EXTRA_SMS_MESSAGE)
        val code = message?.let { Regex("\\d{6}").find(it)?.value }
        if (code != null) {
            viewModel.onSmsReceived(code)
        } else {
            scope.launch {
                snackbarHostState.showSnackbar("No se detectó un código válido en el SMS.")
            }
        }
    }

    // ========================================================================
    // ✅ Listener del Broadcast (Paso 1: Detectar que llegó ALGO)
    // ========================================================================
    DisposableEffect(Unit) {
        val smsReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                if (SmsRetriever.SMS_RETRIEVED_ACTION == intent?.action) {
                    val extras = intent.extras
                    val status = extras?.get(SmsRetriever.EXTRA_STATUS) as? Status

                    when (status?.statusCode) {
                        CommonStatusCodes.SUCCESS -> {
                            // 1. En lugar de leer el mensaje, obtenemos el INTENT de permiso
                            val consentIntent = extras.getParcelable<Intent>(SmsRetriever.EXTRA_CONSENT_INTENT)
                            try {
                                // Lanzamos el pop-up
                                if (consentIntent != null) {
                                    smsConsentLauncher.launch(consentIntent)
                                } else {
                                    scope.launch {
                                        snackbarHostState.showSnackbar("No se pudo abrir el permiso de lectura de SMS.")
                                    }
                                }
                            } catch (e: ActivityNotFoundException) {
                                Log.e("SMS_CONSENT", "Error launching consent intent", e)
                                scope.launch {
                                    snackbarHostState.showSnackbar("No se pudo abrir la lectura automática de SMS.")
                                }
                            }
                        }
                        CommonStatusCodes.TIMEOUT -> {
                            Log.d("SMS_CONSENT", "Timeout waiting for SMS")
                            scope.launch {
                                snackbarHostState.showSnackbar("Tiempo agotado para lectura automática. Ingresa el código manualmente.")
                            }
                        }
                        else -> {
                            scope.launch {
                                snackbarHostState.showSnackbar("No se pudo leer el SMS automáticamente.")
                            }
                        }
                    }
                }
            }
        }

        // Iniciamos la API de Google
        val client = SmsRetriever.getClient(context)
        client.startSmsUserConsent(null) // null = cualquier sender
            .addOnSuccessListener { Log.d("SMS", "Listening for User Consent...") }
            .addOnFailureListener {
                scope.launch {
                    snackbarHostState.showSnackbar("No se pudo iniciar la lectura automática de SMS.")
                }
            }

        // Registramos el receiver
        val intentFilter = IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION)
        try {
            context.registerReceiver(smsReceiver, intentFilter, SmsRetriever.SEND_PERMISSION, null)
        } catch (e: Exception) {
            Log.e("SMS_CONSENT", "Error registering SMS receiver", e)
            scope.launch {
                snackbarHostState.showSnackbar("No se pudo registrar el lector de SMS.")
            }
        }

        onDispose {
            try {
                context.unregisterReceiver(smsReceiver)
            } catch (e: Exception) {
                Log.e("SMS_CONSENT", "Error unregistering SMS receiver", e)
            }
        }
    }
    // ========================================================================

    val onNextClick: (String) -> Unit = onNextClick@{ otp ->
        if (state.isLoading || isResending) return@onNextClick

        val cleanOtp = otp.filter(Char::isDigit).take(6)
        if (cleanOtp.length != 6) {
            viewModel.setOtpError(
                error = OtpError.Incorrect,
                message = "Ingresa un código válido de 6 dígitos."
            )
            return@onNextClick
        }
        onNext(cleanOtp)
    }

    val onResendClick: () -> Unit = onResendClick@{
        if (state.isLoading || isResending) return@onResendClick

        secondsLeft = 190
        isResending = true
        viewModel.onCodeChange("")
        scope.launch {
            try {
                val resentOk = viewModel.onRequestSmsRegister()
                if (!resentOk) {
                    snackbarHostState.showSnackbar("No se pudo reenviar el código SMS. Intenta nuevamente.")
                } else {
                    snackbarHostState.showSnackbar("Código SMS reenviado.")
                }
            } catch (e: Exception) {
                snackbarHostState.showSnackbar("Ocurrió un error al reenviar el SMS.")
            } finally {
                isResending = false
            }
        }
    }

    VerifyPhoneContent(
        step = step,
        totalSteps = totalSteps,
        phoneMasked = phoneMasked,
        otpDigits = state.codeSms,
        otpError = state.otpError,
        otpErrorMessage = state.otpErrorMessage,
        secondsLeft = secondsLeft,
        isLoading = state.isLoading,
        isResending = isResending,
        snackbarHostState = snackbarHostState,
        onBack = onBack,
        onNext = onNextClick,
        onCodeChange = { viewModel.onCodeChange(it) },
        onResendSms = onResendClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerifyPhoneContent(
    step: Int,
    totalSteps: Int,
    phoneMasked: String,
    otpDigits: String,
    otpError: OtpError,
    otpErrorMessage: String?,
    secondsLeft: Int,
    isLoading: Boolean,
    isResending: Boolean,
    snackbarHostState: SnackbarHostState,
    onBack: () -> Unit,
    onNext: (otp: String) -> Unit,
    onCodeChange: (String) -> Unit,
    onResendSms: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val isOtpComplete = otpDigits.length == 6
    val isBusy = isLoading || isResending
    val errorText = otpErrorMessage ?: when (otpError) {
        OtpError.Incorrect -> "Código incorrecto. Inténtalo de nuevo."
        OtpError.Expired -> "El código expiró."
        else -> ""
    }
    val isError = errorText.isNotBlank()
    val canResend = secondsLeft <= 0
    val resendLabel = when {
        isResending -> "Reenviando SMS..."
        canResend -> "Reenviar SMS"
        else -> "Reenviar SMS en ${formatTimer(secondsLeft)}"
    }

    Scaffold(
        containerColor = cs.background,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cs.background)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CustomBackButton(onClick = onBack, modifier = Modifier.heightIn(min = 36.dp))
                Spacer(Modifier.width(12.dp))
                SegmentedProgressBar(
                    modifier = Modifier.weight(1f),
                    step = step,
                    total = totalSteps,
                    active = stepActiveColor(),
                    inactive = stepInactiveColor()
                )
                Spacer(Modifier.width(12.dp))
                Text(text = "$step/$totalSteps", color = cs.onSurfaceVariant, style = MaterialTheme.typography.labelMedium)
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
                Text(text = "Verificación de tu celular", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = cs.onBackground)
                Spacer(Modifier.height(10.dp))
                Text(text = "Ingresa el código enviado a $phoneMasked", style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
                Spacer(Modifier.height(26.dp))

                OtpInputBoxes(
                    value = otpDigits,
                    onValueChange = onCodeChange,
                    modifier = Modifier.fillMaxWidth(),
                    length = 6,
                    isError = isError,
                    enabled = !isBusy,
                    autoFocus = true
                )

                Spacer(Modifier.height(14.dp))

                if (isError) {
                    Text(
                        text = errorText,
                        style = MaterialTheme.typography.bodySmall,
                        color = cs.error
                    )
                }

                Spacer(Modifier.weight(1f))

                Column(modifier = Modifier.navigationBarsPadding()) {
                    CustomButton(
                        label = if (isLoading) "Validando..." else "Siguiente",
                        enabled = isOtpComplete && !isBusy,
                        onClick = { onNext(otpDigits) },
                        trailingIcon = if (!isLoading) {
                            { Icon(Icons.AutoMirrored.Filled.ArrowForward, null) }
                        } else null
                    )

                    Spacer(Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = onResendSms,
                        enabled = canResend && !isBusy,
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
    return "%d:%02d".format(m, s)
}

@Preview(showBackground = true)
@Composable
fun VerifyPhoneScreenPreview() {
    FortunaTheme {
        VerifyPhoneContent(
            step = 2,
            totalSteps = 5,
            phoneMasked = "987***321",
            otpDigits = "",
            otpError = OtpError.None,
            otpErrorMessage = null,
            secondsLeft = 190,
            isLoading = false,
            isResending = false,
            snackbarHostState = SnackbarHostState(),
            onBack = {},
            onNext = {},
            onCodeChange = {},
            onResendSms = {}
        )
    }
}
