package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import com.fortuna.customerfortuna.ui.components.CustomStepHeaderTopBar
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Info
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
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.components.CustomSelectField
import com.fortuna.customerfortuna.ui.copy.SuccessCopy
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.StatusColors
import com.fortuna.customerfortuna.utils.AppColors.Gray500

@Composable
    fun AddBankAccountScreen(
    uiState: AddBankAccountUiState,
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
            "INTERBANK",
            "OTRO"
        )
    }

    Scaffold(
        containerColor = cs.background,
        topBar = {
            CustomStepHeaderTopBar(
                step = uiState.step,
                totalSteps = uiState.totalSteps,
                onBack = onBack
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cs.background)
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                CustomButton(
                    label = if (uiState.isLoading) "Validando..." else "Continuar",
                    enabled = uiState.canContinue && !uiState.isLoading,
                    onClick = onContinue,
                    trailingIcon = {
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                    }
                )
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState())
                .imePadding()

                .padding(bottom = 96.dp)
        ) {

            Spacer(Modifier.height(18.dp))

            Text(
                text = "Agregar Cuenta bancaria",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color = cs.onBackground
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Ingresa tu cuenta para realizar el desembolso.",
                style = MaterialTheme.typography.bodyMedium,
                color = cs.onSurfaceVariant
            )

            Spacer(Modifier.height(18.dp))

            CustomLabel(
                title = "Titular de la cuenta",
                placeholder = "Nombres y apellidos",
                value = uiState.holderName,
                onValueChange = onHolderNameChange,
                enabled = !uiState.isLoading,
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            )

            Spacer(Modifier.height(gap14))

            CustomSelectField(
                title = "Banco",
                value = uiState.bank,
                placeholder = "Seleccionar banco",
                options = bankOptions,
                enabled = !uiState.isLoading,
                onSelect = onBankSelected
            )

            Spacer(Modifier.height(gap14))

            CustomLabel(
                title = "Otro banco",
                placeholder = "Especificar banco",
                value = uiState.otherBank,
                onValueChange = onOtherBankChange,
                enabled = !uiState.isLoading && uiState.isOtherBankEnabled,
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = StatusColors.Indigo
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Desembolso a otros bancos, aplica comisión propia de la entidad por traslado de fondos",
                    color = Gray500,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp
                )
            }

            Spacer(Modifier.height(gap14))

            CustomLabel(
                title = "Número de cuenta",
                placeholder = "Ingresa tu número de cuenta",
                value = uiState.accountNumber,
                onValueChange = onAccountNumberChange,
                enabled = !uiState.isLoading,
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next,
                maxLength = 20
            )

            Spacer(Modifier.height(gap14))

            CustomLabel(
                title = "CCI",
                placeholder = "Ingresa tu CCI",
                value = uiState.cci,
                onValueChange = onCciChange,
                enabled = !uiState.isLoading && uiState.isOtherBankEnabled,
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done,
                maxLength = 20
            )

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AddBankAccountPreview() {
    FortunaTheme {
        AddBankAccountScreen(
            uiState = AddBankAccountUiState(
                holderName = "Juan Pérez",
                bank = "Interbank",
                otherBank = "",
                isOtherBankEnabled = false,
                accountNumber = "123456789",
                cci = "00212345678912345678",
                canContinue = true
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
