package com.fortuna.customerfortuna.features.guarantee.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.features.guarantee.GuaranteeUiState
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.components.CustomSelectField
import com.fortuna.customerfortuna.ui.components.SegmentedProgressBar
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.stepActiveColor
import com.fortuna.customerfortuna.ui.theme.stepInactiveColor

@Composable
fun GuaranteeAddBankAccountScreen(
    state: GuaranteeUiState,
    onBack: () -> Unit,

    onHolderNameChange: (String) -> Unit,
    onBankSelected: (String) -> Unit,
    onOtherBankChange: (String) -> Unit,
    onAccountNumberChange: (String) -> Unit,
    onCciChange: (String) -> Unit,

    onContinue: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val gap14 = 14.dp

    val bankOptions = remember {
        listOf(
            "BCP",
            "Interbank",
            "BBVA",
            "Scotiabank",
            "Banco de la Nación",
            "Caja Arequipa",
            "Caja Huancayo",
            "Otro"
        )
    }

    val stepBlueText = MaterialTheme.colorScheme.secondary
    val stepBlueBg = MaterialTheme.colorScheme.secondaryContainer

    Scaffold(
        containerColor = cs.background,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .statusBarsPadding(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CustomBackButton(onClick = onBack)

                Spacer(Modifier.width(14.dp))

                SegmentedProgressBar(
                    modifier = Modifier.weight(1f),
                    step = state.step,
                    total = state.totalSteps,
                    active = stepActiveColor(),
                    inactive = stepInactiveColor()
                )

                Spacer(Modifier.width(10.dp))

                Text(
                    text = "${state.step}/${state.totalSteps}",
                    fontWeight = FontWeight.Bold,
                    color = cs.onSurface
                )
            }
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .navigationBarsPadding()
            ) {
                CustomButton(
                    label = if (state.isLoading) "Validando..." else "Continuar",
                    enabled = state.canContinueBank && !state.isLoading,
                    onClick = onContinue,
                    trailingIcon = {
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                )
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .imePadding()
                .padding(horizontal = 16.dp)

                .padding(bottom = 96.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = cs.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {

                    androidx.compose.foundation.layout.Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(74.dp)
                            .background(stepBlueBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "PASO 03",
                            color = stepBlueText,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp)
                    ) {
                        Text(
                            text = "Agregar Cuenta\nBancaria",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = cs.onSurface
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            text = "La cuenta bancaria debe estar a tu nombre.",
                            color = cs.onSurfaceVariant,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(Modifier.height(18.dp))

                        CustomLabel(
                            title = "Nombres y apellidos del titular",
                            placeholder = "Escribir nombres",
                            value = state.holderName,
                            onValueChange = onHolderNameChange,
                            enabled = !state.isLoading,
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        )

                        Spacer(Modifier.height(gap14))

                        CustomSelectField(
                            title = "Banco",
                            value = state.bank,
                            placeholder = "Seleccionar banco",
                            options = bankOptions,
                            enabled = !state.isLoading,
                            onSelect = onBankSelected
                        )

                        Spacer(Modifier.height(gap14))

                        CustomLabel(
                            title = "Otro Banco",
                            placeholder = "Escribir Banco",
                            value = state.otherBank,
                            onValueChange = onOtherBankChange,
                            enabled = !state.isLoading && state.isOtherBankEnabled,
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        )

                        Spacer(Modifier.height(gap14))

                        CustomLabel(
                            title = "Número de Cuenta Bancaria",
                            placeholder = "0000000000",
                            value = state.accountNumber,
                            onValueChange = onAccountNumberChange,
                            enabled = !state.isLoading,
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next
                        )

                        Spacer(Modifier.height(gap14))

                        CustomLabel(
                            title = "CCI (Código de Cuenta Interbancaria)",
                            placeholder = "0000000000",
                            value = state.cci,
                            onValueChange = onCciChange,
                            enabled = !state.isLoading,
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        )
                    }
                }
            }

            Spacer(Modifier.height(90.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewGuaranteeAddBankAccountScreen() {
    FortunaTheme {
        GuaranteeAddBankAccountScreen(
            state = GuaranteeUiState(
                step = 3,
                totalSteps = 3,
                holderName = "Juan Pérez",
                bank = "Interbank",
                otherBank = "",
                accountNumber = "123456789",
                cci = "00212345678912345678"
            ),
            onBack = {},
            onHolderNameChange = {},
            onBankSelected = {},
            onOtherBankChange = {},
            onAccountNumberChange = {},
            onCciChange = {},
            onContinue = {}
        )
    }
}
