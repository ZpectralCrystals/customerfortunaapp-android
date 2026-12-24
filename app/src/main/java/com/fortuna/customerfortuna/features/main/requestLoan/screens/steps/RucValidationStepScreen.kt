package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.components.CustomStepHeaderTopBar
import com.fortuna.customerfortuna.ui.components.FortunaLoader
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.StatusColors // ✅ Usando tus tokens de color
import com.fortuna.domain.model.LaborValidationOption

private data class RucScreenContent(
    val title: String,
    val description: String,
    val infoText: String,
    val placeholder: String,
    val helperText: String? = null
)

@Composable
fun RucValidationStepScreen(
    uiState: RucValidationUiState,
    onBack: () -> Unit,
    onRucChange: (String) -> Unit,
    onValidate: () -> Unit,
    onSuccess: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    val content = remember(uiState.flowType) {
        when (uiState.flowType) {
            LaborValidationOption.BOLETA -> RucScreenContent(
                title = "RUC de tu empleador",
                description = "Número de RUC de la empresa donde trabaja, lo puede ver en su boleta de pago.",
                infoText = "Solo podrá consultar un RUC, una sola vez.",
                placeholder = "Escribe RUC (Ej: 20354460184)",
                helperText = null
            )
            else -> RucScreenContent(
                title = "RUC personal",
                description = "Número de RUC con el que emite recibos por honorarios, lo puede ver en su ficha RUC o en sus recibos emitidos.",
                infoText = "Solo podrá consultar un RUC, una sola vez.",
                placeholder = "Escribe tu RUC (10)",
                helperText = "Ejemplo: 10444444446" // ✅ Texto nuevo de Figma
            )
        }
    }

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) onSuccess()
    }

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
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    FortunaLoader(size = 64.dp)
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
                        .verticalScroll(rememberScrollState())
                        .imePadding()
                ) {
                    Spacer(Modifier.height(24.dp))

                    Text(
                        text = content.title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = cs.onBackground,
                        fontSize = 24.sp
                    )

                    Spacer(Modifier.height(12.dp))

                    Text(
                        text = content.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = cs.onSurfaceVariant,
                        fontSize = 15.sp,
                        lineHeight = 22.sp
                    )

                    Spacer(Modifier.height(24.dp))

                    // 1️⃣ Input Field
                    CustomLabel(
                        title = "RUC",
                        placeholder = content.placeholder,
                        value = uiState.ruc,
                        onValueChange = {
                            if (it.all { char -> char.isDigit() } && it.length <= 11) {
                                onRucChange(it)
                            }
                        },
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done,
                        maxLength = 11,
                        isError = uiState.error != null,
                        errorMessage = uiState.error,
                        helperText = content.helperText, // ✅ Inyectamos el helper
                        helperTextColor = StatusColors.InfoText // ✅ Color azul del Theme (el mismo del banner)
                    )

                    // 👉 Espaciado pequeño entre input e info según Figma
                    Spacer(Modifier.height(8.dp))

                    // 2️⃣ INFO BANNER (Ahora abajo del input)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_info_circle),
                            contentDescription = "Información",
                            modifier = Modifier
                                .size(20.dp)
                                .padding(top = 2.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = content.infoText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = StatusColors.InfoTextRuc, // ✅ Blue700
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(Modifier.weight(1f))

                    CustomButton(
                        label = "Siguiente",
                        enabled = uiState.canContinue,
                        onClick = onValidate,
                        trailingIcon = {
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                        }
                    )
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}
// ==========================================
// PREVIEWS
// ==========================================

@Preview(showBackground = true)
@Composable
fun RucValidationStepScreenBoletaPreview() {
    FortunaTheme {
        RucValidationStepScreen(
            uiState = RucValidationUiState(
                ruc = "",
                flowType = LaborValidationOption.BOLETA
            ),
            onBack = {},
            onRucChange = {},
            onValidate = {},
            onSuccess = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RucValidationStepScreenReciboPreview() {
    FortunaTheme {
        RucValidationStepScreen(
            uiState = RucValidationUiState(
                ruc = "10123456789",
                flowType = LaborValidationOption.RECIBO_HONORARIOS
            ),
            onBack = {},
            onRucChange = {},
            onValidate = {},
            onSuccess = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RucValidationStepScreenLoadingPreview() {
    FortunaTheme {
        RucValidationStepScreen(
            uiState = RucValidationUiState(
                isLoading = true
            ),
            onBack = {},
            onRucChange = {},
            onValidate = {},
            onSuccess = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RucValidationStepScreenErrorPreview() {
    FortunaTheme {
        RucValidationStepScreen(
            uiState = RucValidationUiState(
                ruc = "21123456789",
                error = "El RUC de empresa debe empezar con 20",
                flowType = LaborValidationOption.BOLETA
            ),
            onBack = {},
            onRucChange = {},
            onValidate = {},
            onSuccess = {}
        )
    }
}
