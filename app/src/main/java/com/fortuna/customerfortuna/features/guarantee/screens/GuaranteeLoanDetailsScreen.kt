package com.fortuna.customerfortuna.features.guarantee.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.domain.model.GuaranteeSummary
import com.fortuna.customerfortuna.features.guarantee.GuaranteeUiState
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.ErrorDialog
import com.fortuna.customerfortuna.ui.components.SegmentedProgressBar
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.StatusColors
import com.fortuna.customerfortuna.ui.theme.stepActiveColor
import com.fortuna.customerfortuna.ui.theme.stepInactiveColor

@Composable
fun GuaranteeLoanDetailsScreen(
    state: GuaranteeUiState,
    onBack: () -> Unit,
    onInstallmentsChange: (Int) -> Unit,
    onPayDayChange: (Int) -> Unit,
    onConfirm: () -> Unit,
    onDismissError: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    val cuotasOptions = state.availableInstallments
    val diasOptions = listOf(5, 10, 15, 20, 25, 30)

    var cuotasExpanded by remember { mutableStateOf(false) }
    var diasExpanded by remember { mutableStateOf(false) }

    val canConfirm = state.payDay != null

    val confirmContainer = if (canConfirm) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.surfaceVariant
    val confirmContent = if (canConfirm) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.onSurfaceVariant

    val stepBlueText = MaterialTheme.colorScheme.secondary
    val stepBlueBg = MaterialTheme.colorScheme.secondaryContainer

    Scaffold(
        containerColor = cs.background,
        topBar = {
            GuaranteeHeader(
                step = state.step,
                totalSteps = state.totalSteps,
                onBack = onBack
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .navigationBarsPadding()
            ) {
                CustomButton(
                    label = if (state.isLoading) "" else if (state.showSummary) "Continuar" else "Calcular",
                    enabled = canConfirm && !state.isLoading,
                    onClick = { if (canConfirm) onConfirm() },
                    containerColor = confirmContainer,
                    contentColor = confirmContent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                )

                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .size(24.dp),
                        color = MaterialTheme.colorScheme.surface,
                        strokeWidth = 2.dp
                    )
                }
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = cs.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(74.dp)
                            .background(stepBlueBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "PASO 02",
                            color = stepBlueText,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Préstamo Oportunidad 2.0",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = cs.onSurface
                        )

                        Spacer(Modifier.height(18.dp))

                        Text(
                            text = "Monto a solicitar",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "S/ ${state.amountInt}",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = cs.onSurface
                        )

                        Spacer(Modifier.height(16.dp))

                        Text(
                            text = "Garantía (Puntos)",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "${state.amountInt} pts",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = cs.onSurface
                        )

                        Spacer(Modifier.height(22.dp))

                        SectionLabel(text = "Pagar con")
                        Spacer(Modifier.height(8.dp))

                        DropdownField(
                            value = "${state.installments} cuota${if (state.installments == 1) "" else "s"}",
                            expanded = cuotasExpanded,
                            onExpandedChange = { cuotasExpanded = it },
                            items = cuotasOptions.map { it.toString() },
                            onSelect = { selected ->
                                val n = selected.toIntOrNull() ?: 1
                                onInstallmentsChange(n)
                            }
                        )

                        Spacer(Modifier.height(18.dp))

                        SectionLabel(text = "Dia de pago")
                        Spacer(Modifier.height(8.dp))

                        DropdownField(
                            value = state.payDay?.toString() ?: "seleccionar",
                            expanded = diasExpanded,
                            onExpandedChange = { diasExpanded = it },
                            items = diasOptions.map { it.toString() },
                            onSelect = { selected ->
                                val day = selected.toIntOrNull() ?: return@DropdownField
                                onPayDayChange(day)
                            }
                        )

                        Spacer(Modifier.height(18.dp))

                        if (state.showSummary) {
                            SummaryBox(
                                summary = state.summary,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(100.dp))
        }

        ErrorDialog(
            show = state.showBackendError,
            onDismiss = onDismissError,
            onGoHome = onDismissError,
            message = state.backendErrorMessage
        )
    }
}

@Composable
private fun GuaranteeHeader(
    step: Int,
    totalSteps: Int,
    onBack: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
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
            step = step,
            total = totalSteps,
            active = stepActiveColor(),
            inactive = stepInactiveColor()
        )

        Spacer(Modifier.width(10.dp))

        Text(
            text = "$step/$totalSteps",
            fontWeight = FontWeight.Bold,
            color = cs.onSurface
        )
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
        fontSize = 16.sp,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun DropdownField(
    value: String,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    items: List<String>,
    onSelect: (String) -> Unit
) {
    val cs = MaterialTheme.colorScheme
    Box(modifier = Modifier.fillMaxWidth()) {

        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = cs.surface,
                unfocusedContainerColor = cs.surface,
                focusedTextColor = cs.onSurface,
                unfocusedTextColor = cs.onSurface,
                focusedBorderColor = MaterialTheme.colorScheme.outline,
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                cursorColor = cs.primary
            )
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .clickable { onExpandedChange(!expanded) }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandedChange(false) },
            modifier = Modifier.background(cs.surface).fillMaxWidth()
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(text = item, color = cs.onSurface) },
                    onClick = {
                        onSelect(item)
                        onExpandedChange(false)
                    }
                )
            }
        }
    }
}

@Composable
private fun SummaryBox(
    summary: GuaranteeSummary,
    modifier: Modifier = Modifier
) {

    val boxBg = StatusColors.InfoBackground

    Column(
        modifier = modifier
            .background(boxBg, RoundedCornerShape(14.dp))
            .padding(horizontal = 18.dp, vertical = 18.dp)
    ) {
        SummaryItem(
            "Mi cuota mensual sería",
            summary.monthlyInstallment,
            valueSize = 26.sp
        )
        Spacer(Modifier.height(22.dp))

        SummaryItem(
            "Tasa efectiva anual (TEA)",
            summary.tea,
            valueSize = 22.sp
        )
        Spacer(Modifier.height(22.dp))

        SummaryItem(
            "Tasa de costo efectiva anual (TCEA)",
            summary.tcea,
            valueSize = 22.sp
        )
        Spacer(Modifier.height(22.dp))

        SummaryItem(
            "Comisión por cierre de crédito",
            summary.creditClosingFee,
            valueSize = 22.sp
        )
        Spacer(Modifier.height(22.dp))

        SummaryItem(
            "Comisión por cierre de crédito",
            summary.platformFee,
            valueSize = 22.sp
        )
        Spacer(Modifier.height(22.dp))

        SummaryItem(
            "Total a pagar",
            summary.totalToPay,
            valueSize = 26.sp
        )
    }
}

@Composable
private fun SummaryItem(
    label: String,
    value: String,
    valueSize: TextUnit
) {
    Text(
        text = label,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 18.sp,
        fontWeight = FontWeight.Medium
    )
    Spacer(Modifier.height(8.dp))
    Text(
        text = value,
        color = MaterialTheme.colorScheme.onSurface,
        fontSize = valueSize,
        fontWeight = FontWeight.ExtraBold
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewGuaranteeLoanDetailsScreen() {
    FortunaTheme {
        GuaranteeLoanDetailsScreen(
            state = GuaranteeUiState(
                amountText = "475",
                step = 2,
                totalSteps = 2,
                installments = 1,
                payDay = null,
                showSummary = true,
                summary = GuaranteeSummary(
                    monthlyInstallment = "S/47.20",
                    tea = "35%",
                    tcea = "19456.79%",
                    platformFee = "S/42.5",
                    totalToPay = "S/94.40"
                )
            ),
            onBack = {},
            onInstallmentsChange = {},
            onPayDayChange = {},
            onConfirm = {},
            onDismissError = {}
        )
    }
}
