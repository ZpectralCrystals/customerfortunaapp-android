package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import com.fortuna.customerfortuna.ui.components.CustomStepHeaderTopBar
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.fortuna.customerfortuna.utils.AppColors

@Composable
fun SelfieConfirmationScreen(
    uiState: SelfieConfirmationUiState,
    onBack: () -> Unit,
    onConfirmSelfie: () -> Unit,
    onDismissError: () -> Unit,
    onGoHome: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    val accentBlue = AppColors.Blue500
    val softBlueBg = AppColors.BlueLight50
    val cardBorder = AppColors.BlueGray100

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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {

            Spacer(Modifier.height(16.dp))

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = cs.surface,
                border = BorderStroke(1.dp, cardBorder),
                tonalElevation = 0.dp,
                shadowElevation = 0.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = softBlueBg,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "CONFIRMA SOLICITUD PRÉSTAMO",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = accentBlue,
                            modifier = Modifier.padding(vertical = 12.dp, horizontal = 12.dp)
                        )
                    }

                    Spacer(Modifier.height(18.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_selfie),
                            contentDescription = null,
                            modifier = Modifier.size(110.dp)
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Confirma solicitud Préstamo",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = cs.onBackground,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(6.dp))

                    Text(
                        text = "Confirma la aceptación del préstamo con una foto.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = cs.onSurfaceVariant,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(14.dp))

                    BulletItem(
                        text = "Necesitamos que tomes una selfie en vivo. Asegúrate de estar en un lugar con buena luz y sin objetos que cubran tu rostro."
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            CustomButton(
                label = "Confirmar con Selfie",
                enabled = !uiState.isLoading,
                onClick = onConfirmSelfie
            )

            Spacer(Modifier.height(18.dp))
        }

        ErrorDialog(
            show = uiState.showBackendError,
            onDismiss = onDismissError,
            onGoHome = onGoHome,
            message = uiState.backendErrorMessage
        )

        if (uiState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                FortunaLoader(size = 64.dp)
            }
        }
    }
}

@Composable
private fun BulletItem(text: String) {
    val cs = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyMedium,
            color = cs.onBackground
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = cs.onBackground,
            modifier = Modifier.weight(1f)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SelfieConfirmationPreview() {
    FortunaTheme {
        SelfieConfirmationScreen(
            uiState = SelfieConfirmationUiState(isConfirmed = false),
            onBack = {},
            onConfirmSelfie = {},
            onDismissError = {},
            onGoHome = {}
        )
    }
}
