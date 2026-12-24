
package com.fortuna.customerfortuna.features.auth.login

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.ErrorDialog
import com.fortuna.customerfortuna.ui.components.LegalCheckbox
import com.fortuna.customerfortuna.ui.components.TermsAndConditionsDialog
import com.fortuna.customerfortuna.ui.components.rememberHtmlFromAssets
import com.fortuna.customerfortuna.ui.components.rememberTermsAndConditionsDialogController
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginPasswordScreen(
    dni: String,
    password: String,
    accepted: Boolean,
    onPasswordChange: (String) -> Unit,
    onAcceptedChange: (Boolean) -> Unit,
    isLoading: Boolean,
    showBackendError: Boolean,
    onDismissError: () -> Unit,
    onLogin: () -> Unit,
    onRecoverPassword: () -> Unit,
    onGoToRegister: () -> Unit
) {

    val cs = MaterialTheme.colorScheme

    var showPassword by rememberSaveable { mutableStateOf(false) }
    val context = LocalContext.current
    val termsHtml = rememberHtmlFromAssets(context, "terminos_condiciones.html")
    val privacyHtml = rememberHtmlFromAssets(context, "politica_privacidad.html")
    val dialogController = rememberTermsAndConditionsDialogController()

    val buttonEnabled = password.isNotBlank() && !isLoading

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = cs.outline,
        unfocusedBorderColor = cs.outline,
        focusedContainerColor = Color.Transparent,
        unfocusedContainerColor = Color.Transparent,
        cursorColor = cs.primary,
        errorBorderColor = cs.error
    )

    val labelStyle = MaterialTheme.typography.bodyMedium.copy(
        fontWeight = FontWeight.Medium,
        color = cs.onSurface
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(cs.primaryContainer)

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

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.45f)
            ) {

                Image(
                    painter = painterResource(id = R.drawable.fortuna_logo),
                    contentDescription = "Fortuna",
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 168.dp)
                        .size(width = 236.dp, height = 36.dp),
                    contentScale = ContentScale.Fit
                )
            }

            val cardShape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.55f)
                    .clip(cardShape),
                shape = cardShape,
                color = cs.surface
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp, vertical = 32.dp)
                ) {

                    Text(
                        text = "Iniciar Sesión",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 26.sp,
                            color = cs.onSurface
                        )
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(text = "Documentos de identidad (DNI)", style = labelStyle)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = dni,
                        onValueChange = {},
                        readOnly = true,
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = fieldColors,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(color = cs.onSurface)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(text = "Contraseña", style = labelStyle)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = onPasswordChange,
                        singleLine = true,
                        placeholder = {
                            Text(text = "Contraseña", color = cs.onSurfaceVariant)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),

                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        colors = fieldColors,

                        trailingIcon = {
                            IconButton(onClick = { showPassword = !showPassword }) {
                                Icon(

                                    imageVector = if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                    contentDescription = null,
                                    tint = cs.onSurfaceVariant
                                )
                            }
                        }
                    )

                    Spacer(Modifier.height(16.dp))

                   /* LegalCheckbox(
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

                    Spacer(Modifier.height(16.dp))*/

                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxWidth()) {
                        CustomButton(
                            label = if (isLoading) "" else "Iniciar sesión",
                            enabled = buttonEnabled,
                            onClick = {
                                Log.d("AUTH_FLOW", "UI submit usuario=$dni")
                                onLogin()
                            }
                        )

                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = cs.onPrimary,
                                strokeWidth = 2.dp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Recuperar contraseña",
                            modifier = Modifier.clickable { onRecoverPassword() },
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                textDecoration = TextDecoration.Underline,
                                color = cs.onSurface
                            )
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "¿No tienes cuenta? ",
                            style = MaterialTheme.typography.bodyMedium,
                            color = cs.onSurfaceVariant
                        )
                        Text(
                            text = "Crea una cuenta ahora",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = cs.secondary
                            ),
                            modifier = Modifier.clickable { onGoToRegister() }
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }

        ErrorDialog(
            show = showBackendError,
            onDismiss = onDismissError,
            onGoHome = onDismissError ,
            message = "Contraseña / DNI incorrectos"
        )

        TermsAndConditionsDialog(controller = dialogController)
    }
}

@Preview(name = "Correccion Final", showBackground = true, heightDp = 800)
@Composable
private fun LoginPasswordScreenPreview() {
    FortunaTheme {
        var pass by remember { mutableStateOf("") }

        LoginPasswordScreen(
            dni = "72345678",
            password = pass,
            accepted = false,
            onPasswordChange = { pass = it },
            onAcceptedChange = {},
            isLoading = false,
            showBackendError = false,
            onDismissError = {},
            onLogin = {},
            onRecoverPassword = {},
            onGoToRegister = {}
        )
    }
}
