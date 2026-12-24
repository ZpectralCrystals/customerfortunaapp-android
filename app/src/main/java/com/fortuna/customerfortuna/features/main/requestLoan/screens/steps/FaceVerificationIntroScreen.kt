package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import com.fortuna.customerfortuna.ui.components.CustomStepHeaderTopBar
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun FaceVerificationIntroScreen(
    uiState: FaceVerificationUiState,
    onBack: () -> Unit,
    onNext: () -> Unit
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
            Spacer(Modifier.height(22.dp))

            Text(
                text = "Verificación Facial",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color = cs.onBackground
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Para mayor seguridad, vamos a comparar tu rostro con la foto de tu DNI.",
                style = MaterialTheme.typography.bodyMedium,
                color = cs.onSurfaceVariant
            )

            Spacer(Modifier.height(22.dp))

            FaceIllustrationPlaceholder(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            )

            Spacer(Modifier.height(18.dp))

            BulletListSingle(
                text = "Necesitamos que tomes una selfie en vivo. Asegúrate de estar en un lugar con buena luz y sin objetos que cubran tu rostro."
            )

            Spacer(Modifier.weight(1f))

            CustomButton(
                label = "Siguiente",
                enabled = !uiState.isLoading,
                onClick = onNext
            )

            Spacer(Modifier.height(18.dp))
        }
    }
}

@Composable
private fun BulletListSingle(text: String) {
    val cs = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyLarge,
            color = cs.onBackground
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = cs.onBackground
        )
    }
}

@Composable
private fun FaceIllustrationPlaceholder(modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Surface(
            color = cs.surfaceVariant.copy(alpha = 0.25f),
            shape = MaterialTheme.shapes.large,
            modifier = Modifier.size(140.dp)
        ) {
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
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FaceVerificationIntroPreview() {
    FortunaTheme {
        FaceVerificationIntroScreen(
            uiState = FaceVerificationUiState(isVerified = false),
            onBack = {},
            onNext = {}
        )
    }
}
