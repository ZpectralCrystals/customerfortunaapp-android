package com.fortuna.customerfortuna.features.auth.login

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.HeadsetMic
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.ContactHelpDialog
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.components.FortunaSnack
import com.fortuna.customerfortuna.ui.components.FortunaSnackType
import com.fortuna.customerfortuna.ui.components.FortunaSnackbarHost
import com.fortuna.customerfortuna.ui.components.showFortunaSnack
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun LoginScreen(
    dni: String,
    onDniChange: (String) -> Unit,
    successMessage: String? = null,
    onLogin: () -> Unit = {},
    onGoToRegister: () -> Unit = {}
) {
    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    var showContactDialog by rememberSaveable { mutableStateOf(false) }
    val isValidDni = dni.length == 8
    val buttonEnabled = isValidDni
    LaunchedEffect(successMessage) {
        val message = successMessage?.takeIf { it.isNotBlank() } ?: return@LaunchedEffect
        snackbarHostState.showFortunaSnack(
            FortunaSnack(message = message, type = FortunaSnackType.SUCCESS)
        )
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(cs.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .imePadding()
    ) {
        Image(
            painter = painterResource(id = R.drawable.fortuna_login_bg_login),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter
        )

        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.fortuna_login_illustration),
                    contentDescription = null,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .size(600.dp)
                        .offset(y = 100.dp),
                    contentScale = ContentScale.Fit
                )
                Image(
                    painter = painterResource(id = R.drawable.fortuna_logo),
                    contentDescription = "Fortuna",
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(start = 24.dp, top = 72.dp)
                        .size(width = 136.dp, height = 21.dp),
                    contentScale = ContentScale.Fit
                )
                OutlinedButton(
                    onClick = { showContactDialog = true },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 56.dp, end = 24.dp)
                        .height(52.dp),
                    shape = RoundedCornerShape(28.dp),
                    border = BorderStroke(2.dp, Color.White),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.HeadsetMic,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Ayuda",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f), // Llena el resto de la pantalla hacia abajo
                shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
                color = cs.surface
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 24.dp, end = 24.dp, top = 32.dp, bottom = 16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f) // Expande para empujar el footer al fondo
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(
                            text = "Ingresa a Fortuna",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 26.sp
                            ),
                            color = cs.onBackground
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        CustomLabel(
                            title = "Documentos de identidad (DNI)",
                            placeholder = "00000000",
                            value = dni,
                            onValueChange = { input ->
                                if (input.all { it.isDigit() }) onDniChange(input.take(8))
                            },
                            maxLength = 8,
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done,
                            isError = dni.isNotEmpty() && dni.length < 8,
                            errorMessage = "El DNI debe tener 8 dígitos",
                            cs = cs
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        CustomButton(
                            label = "Ingresar",
                            enabled = buttonEnabled,
                            onClick = onLogin
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "® FORTUNA FINTECH SAC",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF9CA3AF),
                                fontSize = 11.sp,
                                letterSpacing = 0.5.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "RUC 20605652183",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Normal,
                                color = Color(0xFF9CA3AF),
                                fontSize = 11.sp,
                                letterSpacing = 0.5.sp
                            )
                        )
                    }
                }
            }
        }
        FortunaSnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 12.dp)
        )
        if (showContactDialog) {
            ContactHelpDialog(
                onDismiss = { showContactDialog = false },
                // ✅ LLAMAMOS A LA NUEVA FUNCIÓN QUE FUERZA EL SELECTOR
                onWhatsappClick = { context.openWhatsApp("51993531820") },
                onEmailClick = { context.openEmail("creditos@fortuna.com.pe") },
                onPhoneClick = { context.openDial("015101809") }
            )
        }
    }
}
private fun Context.openWhatsApp(phone: String) {
    runCatching {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("whatsapp://send?phone=$phone"))
        val chooser = Intent.createChooser(intent, "Abrir WhatsApp con...")
        startActivity(chooser)
    }.onFailure {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/$phone")))
    }
}
private fun Context.openEmail(email: String) {
    runCatching {
        startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email")))
    }
}
private fun Context.openDial(phone: String) {
    runCatching {
        startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")))
    }
}
@Preview(showBackground = true, heightDp = 800)
@Composable
fun LoginScreenPreview() {
    FortunaTheme {
        LoginScreen(
            dni = "",
            onDniChange = {},
            successMessage = null,
            onLogin = {},
            onGoToRegister = {}
        )
    }
}