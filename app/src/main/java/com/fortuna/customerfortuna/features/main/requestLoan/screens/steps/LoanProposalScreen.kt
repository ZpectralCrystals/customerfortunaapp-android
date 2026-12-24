package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import com.fortuna.customerfortuna.ui.components.CustomStepHeaderTopBar
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomSelectField
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.StatusColors

@Composable
fun LoanProposalScreen(
    uiState: LoanProposalUiState,
    onBack: () -> Unit,

    onDecreaseAmount: () -> Unit,
    onIncreaseAmount: () -> Unit,

    onPaidWithSelected: (String) -> Unit,
    onPayDaySelected: (String) -> Unit, // ✅ Nuevo callback
    onSubmit: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val scrollState = rememberScrollState()

    val gap24 = 24.dp

    val paidWithOptions = remember { listOf("1 cuota", "2 cuotas") }

    LaunchedEffect(uiState.showSummary) {
        if (uiState.showSummary) {
            scrollState.animateScrollTo(scrollState.maxValue)
        }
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
                    .padding(horizontal = 32.dp, vertical = 16.dp)
            ) {
                CustomButton(
                    label = if (uiState.isLoading) "Procesando..." else if (uiState.showSummary) "Continuar" else "Calcular",
                    enabled = uiState.canSubmit && !uiState.isLoading,
                    onClick = onSubmit
                )
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 32.dp)
                .verticalScroll(scrollState)
                .imePadding()
        ) {

            Spacer(Modifier.height(18.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Préstamo Primer Paso",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = StatusColors.Warning
                )

                Spacer(Modifier.height(12.dp))

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, StatusColors.Warning),
                    color = cs.background
                ) {
                    Text(
                        text = uiState.rangeText,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = cs.onBackground
                    )
                }

                Spacer(Modifier.height(24.dp))

                Image(
                    painter = painterResource(R.drawable.ic_loan_p),
                    contentDescription = null,
                    modifier = Modifier.size(90.dp)
                )

                Spacer(Modifier.height(16.dp))

                Text(
                    text = "Elije el monto, cuotas y dia de pago",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = cs.onBackground
                )
            }

            Spacer(Modifier.height(32.dp))

            Text(
                text = "Monto a solicitar",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = cs.onBackground
            )

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (uiState.canDecreaseAmount) cs.surfaceVariant.copy(alpha = 0.5f) else cs.surfaceVariant.copy(alpha = 0.2f))
                        .clickable(enabled = uiState.canDecreaseAmount, onClick = onDecreaseAmount),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Remove,
                        contentDescription = "Reducir",
                        tint = if (uiState.canDecreaseAmount) cs.onSurfaceVariant else cs.outlineVariant
                    )
                }

                Spacer(Modifier.width(12.dp))

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .border(1.dp, cs.outlineVariant, RoundedCornerShape(12.dp))
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(text = "S/", color = cs.onBackground, fontWeight = FontWeight.SemiBold)
                    Text(
                        text = uiState.amount,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        color = cs.onBackground
                    )
                }

                Spacer(Modifier.width(12.dp))

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (uiState.canIncreaseAmount) cs.onBackground else cs.surfaceVariant)
                        .clickable(enabled = uiState.canIncreaseAmount, onClick = onIncreaseAmount),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Aumentar",
                        tint = if (uiState.canIncreaseAmount) cs.background else cs.onSurfaceVariant
                    )
                }
            }

            Spacer(Modifier.height(gap24))

            CustomSelectField(
                title = "Pagado con",
                value = uiState.paidWith,
                placeholder = "Seleccionar",
                options = paidWithOptions,
                onSelect = onPaidWithSelected
            )

            Spacer(Modifier.height(gap24))

            // ✅ Selector dinámico para Día de pago
            CustomSelectField(
                title = if (uiState.isPayDayFixed) "Día de pago " else "Día de pago",
                value = uiState.payDay,
                placeholder = "Seleccionar",
                options = if (uiState.isPayDayFixed) listOf(uiState.payDay) else uiState.payDayOptions,
                enabled = !uiState.isPayDayFixed,
                onSelect = onPayDaySelected
            )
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
                    text = "En plazos quincenales, las fechas de pago se generan automáticamente.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = StatusColors.InfoTextRuc,
                    fontWeight = FontWeight.Medium
                )
            }
            Spacer(Modifier.height(gap24))


            CustomSelectField(
                title = "Tipo de cuota",
                value = uiState.installmentType,
                placeholder = "",
                options = listOf(uiState.installmentType),
                enabled = false,
                onSelect = {}
            )

            Spacer(Modifier.height(gap24))


            if (uiState.showSummary) {
            Text(
                text = "Fecha pago primera cuota",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = cs.onBackground
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = uiState.firstInstallmentDate,
                style = MaterialTheme.typography.bodyLarge,
                color = cs.onBackground
            )

            Spacer(Modifier.height(32.dp))


                SummaryCard(uiState = uiState)
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SummaryCard(uiState: LoanProposalUiState) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = StatusColors.IndigoBackground,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            KeyValueSummary("Mi cuota mensual sería", asSoles(uiState.monthlyInstallment))
            KeyValueSummary("Tasa efectiva anual (TEA)", uiState.tea)
            KeyValueSummary("Tasa de costo efectiva anual (TCEA)", uiState.tcea)
            KeyValueSummary("Comisión por cierre de crédito", asSoles(uiState.closingFee))
            KeyValueSummary("Total a pagar", asSoles(uiState.totalToPay))
        }
    }
}

private fun asSoles(value: String): String {
    val trimmed = value.trim()
    return if (trimmed.startsWith("S/", ignoreCase = true)) trimmed else "S/$trimmed"
}

@Composable
private fun KeyValueSummary(label: String, value: String) {
    val cs = MaterialTheme.colorScheme
    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = cs.onSurfaceVariant
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = cs.onBackground
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoanProposalScreenPreview() {
    FortunaTheme {
        LoanProposalScreen(
            uiState = LoanProposalUiState(
                step = 3,
                totalSteps = 9,
                rangeText = "Solicita desde s/300 hasta s/3000",
                amount = "300",
                paidWith = "1 cuota",
                payDay = "15",
                installmentType = "Quincenal",
                canSubmit = true
            ),
            onBack = {},
            onDecreaseAmount = {},
            onIncreaseAmount = {},
            onPaidWithSelected = {},
            onPayDaySelected = {},
            onSubmit = {}
        )
    }
}
