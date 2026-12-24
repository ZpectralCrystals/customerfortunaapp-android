package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import com.fortuna.customerfortuna.ui.components.CustomStepHeaderTopBar
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.SuccessGifOnce
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun FaceVerificationSuccessScreen(
    uiState: FaceVerificationUiState,
    onBack: () -> Unit,
    onContinue: () -> Unit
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(42.dp))

            SuccessGifOnce(
                gifRes = R.drawable.success_check,
                staticRes = R.drawable.success_check_static,
                playMs = 1800L,
                imageSize = 170.dp,
                boxHeight = 190.dp
            )

            Spacer(Modifier.height(26.dp))

            Text(
                text = "Verificación exitosa",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color = cs.onBackground,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.weight(1f))

            CustomButton(
                label = "Continuar",
                enabled = !uiState.isLoading,
                onClick = onContinue,
                trailingIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null
                    )
                }
            )

            Spacer(Modifier.height(18.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FaceVerificationSuccessPreview() {
    FortunaTheme {
        FaceVerificationSuccessScreen(
            uiState = FaceVerificationUiState(isVerified = true),
            onBack = {},
            onContinue = {}
        )
    }
}
