package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import com.fortuna.customerfortuna.ui.components.CustomStepHeaderTopBar
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.ErrorDialog
import com.fortuna.customerfortuna.ui.components.FortunaLoader
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun IdentityVerificationIntroScreen(
    uiState: IdentityVerificationUiState,
    onBack: () -> Unit,
    onNext: () -> Unit,
    onDismissError: () -> Unit,
    onGoHome: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    Scaffold(
        containerColor = cs.background,
        topBar = {
            CustomStepHeaderTopBar(
                step = uiState.step,
                totalSteps = uiState.totalSteps,
                onBack = onBack
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (uiState.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    FortunaLoader(size = 64.dp)
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 32.dp)
                ) {

                    Spacer(Modifier.height(24.dp))

                    Text(
                        text = "Verificación de identidad",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = cs.onBackground
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "Para continuar, necesitamos verificar tu identidad.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = cs.onBackground.copy(alpha = 0.85f)
                    )

                    Spacer(Modifier.height(48.dp))

                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_id_card),
                            contentDescription = "Documento de identidad",
                            modifier = Modifier.width(160.dp)
                        )
                    }

                    Spacer(Modifier.height(48.dp))

                    BulletList(
                        items = listOf(
                            "Sube una foto clara y legible de tu Documento Nacional de Identidad (DNI) por ambos lados.",
                            "Si eres extranjero, puedes subir tu Carné de Extranjería o Pasaporte vigente."
                        )
                    )

                    Spacer(Modifier.weight(1f))

                    CustomButton(
                        label = "Siguiente",
                        enabled = !uiState.isLoading,
                        onClick = onNext
                    )

                    Spacer(Modifier.height(32.dp))
                }
            }
        }

        ErrorDialog(
            show = uiState.showBackendError,
            onDismiss = onDismissError,
            onGoHome = onGoHome,
            message = uiState.backendErrorMessage
        )
    }
}

@Composable
private fun BulletList(items: List<String>) {
    val cs = MaterialTheme.colorScheme

    // Usamos Arrangement.spacedBy(24.dp) para respetar el "Espaciado 24px" de Figma
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        items.forEach { text ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top // Alinea el bullet con la primera línea de texto
            ) {
                Text(
                    text = "•",
                    style = MaterialTheme.typography.bodyLarge,
                    color = cs.onBackground,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(end = 12.dp)
                )
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = cs.onBackground.copy(alpha = 0.85f),
                    lineHeight = MaterialTheme.typography.bodyLarge.lineHeight
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun IdentityVerificationIntroPreview() {
    FortunaTheme {
        IdentityVerificationIntroScreen(
            uiState = IdentityVerificationUiState(isUploaded = false),
            onBack = {},
            onNext = {},
            onDismissError = {},
            onGoHome = {}
        )
    }
}
