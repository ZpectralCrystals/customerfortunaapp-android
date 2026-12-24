package com.fortuna.customerfortuna.features.auth.recover

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.fortuna.core.utils.maskPhone
import com.fortuna.customerfortuna.navigation.Route
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

/**
 * Pantalla de Paso 1: Ingreso de DNI y celular para recuperación de contraseña.
 * Solicita código SMS al backend.
 *
 * Esta pantalla usa el patrón ViewModel con event-driven navigation.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecoverPasswordScreen(
    navController: NavHostController,
    viewModel: RecoverViewModel
) {
    val state by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Collect navigation events
    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is RecoverEvent.NavigateToOtp -> {
                    navController.navigate(Route.RecoverOtp.route)
                }
                else -> { /* handled elsewhere */ }
            }
        }
    }

    // Show error in snackbar
    LaunchedEffect(state.errorMessage) {
        state.errorMessage?.let { error ->
            snackbarHostState.showSnackbar(error)
            viewModel.clearError()
        }
    }

    RecoverPasswordScreenContent(
        state = state,
        snackbarHostState = snackbarHostState,
        onDniChange = viewModel::onDniChange,
        onPhoneChange = viewModel::onPhoneChange,
        onBackClick = { navController.popBackStack() },
        onSendSmsClick = {
            // Set masked phone before sending
            viewModel.onPhoneMaskedChange(maskPhone(state.phone))
            viewModel.sendRecoverySms()
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecoverPasswordScreenContent(
    state: RecoverUiState,
    snackbarHostState: SnackbarHostState,
    onDniChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onBackClick: () -> Unit,
    onSendSmsClick: () -> Unit,
) {
    val cs = MaterialTheme.colorScheme
    val isButtonEnabled = state.dni.length == 8 &&
            state.phone.length == 9 &&
            !state.isLoading

    Scaffold(
        containerColor = cs.background,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = cs.error,
                    contentColor = cs.onError
                )
            }
        },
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
                    onClick = onBackClick,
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
                    text = "Recuperar contraseña",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = cs.onBackground,
                    lineHeight = 30.sp
                )

                Spacer(Modifier.height(10.dp))

                Text(
                    text = "¿Tienes problemas para recordar tu contraseña? Por favor, ingresa tu número de celular para enviarte una nueva contraseña.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = cs.onSurfaceVariant
                )

                Spacer(Modifier.height(18.dp))

                CustomLabel(
                    title = "DNI registrado",
                    placeholder = "Escribe el DNI",
                    value = state.dni,
                    onValueChange = onDniChange,
                    keyboardType = KeyboardType.Number,
                    maxLength = 8
                )

                Spacer(Modifier.height(12.dp))

                CustomLabel(
                    title = "Celular registrado",
                    placeholder = "Escribe el celular",
                    value = state.phone,
                    onValueChange = onPhoneChange,
                    keyboardType = KeyboardType.Phone,
                    maxLength = 9
                )

                Spacer(Modifier.weight(1f))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                ) {
                    CustomButton(
                        label = if (state.isLoading) "Enviando..." else "Enviar SMS",
                        enabled = isButtonEnabled,
                        onClick = onSendSmsClick,
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "Enviar SMS"
                            )
                        }
                    )

                    Spacer(Modifier.height(22.dp))
                }
            }

            // Loading overlay
            if (state.isLoading) {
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

@Preview(showBackground = true)
@Composable
fun RecoverPasswordScreenPreview() {
    FortunaTheme {
        RecoverPasswordScreenContent(
            state = RecoverUiState(dni = "12345678", phone = "987654321"),
            snackbarHostState = remember { SnackbarHostState() },
            onDniChange = {},
            onPhoneChange = {},
            onBackClick = {},
            onSendSmsClick = {}
        )
    }
}
