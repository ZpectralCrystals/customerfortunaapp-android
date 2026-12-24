package com.fortuna.customerfortuna.features.main.points.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.features.main.points.state.PointsRechargeUiState
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomOutlinedButton
import com.fortuna.customerfortuna.ui.components.ErrorDialog
import com.fortuna.customerfortuna.ui.components.SegmentedProgressBar
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.stepActiveColor
import com.fortuna.customerfortuna.ui.theme.stepInactiveColor

@Composable
fun PointsRechargeAmountScreen(
    onBack: () -> Unit,
    onCancel: () -> Unit,
    onConfirmClick: () -> Unit,
    state: PointsRechargeUiState,
    onAmountChange: (String) -> Unit,
    onDismissError: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    val activeGreen = MaterialTheme.colorScheme.tertiary
    val stepBlueText = MaterialTheme.colorScheme.secondary
    val stepBlueBg = MaterialTheme.colorScheme.secondaryContainer

    val showValidation = state.showValidation
    val isValid = state.isValidAmount

    val borderColor = when {
        !showValidation -> MaterialTheme.colorScheme.outline
        isValid -> activeGreen
        else -> MaterialTheme.colorScheme.error
    }

    val confirmContainerColor =
        if (isValid) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.surfaceVariant
    val confirmContentColor =
        if (isValid) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onSurfaceVariant

    Scaffold(
        containerColor = cs.background,
        topBar = {
            PointsRechargeHeader(
                step = state.step,
                totalSteps = state.totalSteps,
                onBack = onBack
            )
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .navigationBarsPadding(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CustomButton(
                    label = if (state.isLoading) "" else "Confirmar recarga",
                    enabled = isValid && !state.isLoading,
                    onClick = { if (isValid) onConfirmClick() },
                    containerColor = confirmContainerColor,
                    contentColor = confirmContentColor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                )

                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .size(24.dp),
                        color = MaterialTheme.colorScheme.background,
                        strokeWidth = 2.dp
                    )
                }

                CustomOutlinedButton(
                    label = "Cancelar",
                    onClick = onCancel,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                )
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(top = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = cs.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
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
                            text = "PASO 01",
                            color = stepBlueText,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            letterSpacing = 1.sp
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Confirmar",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = cs.onSurface,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(14.dp))

                        RechargeMoneyInput(
                            value = state.amountText,
                            onValueChange = onAmountChange,
                            borderColor = borderColor
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            text = "Desde s/${money(state.minAmount)} hasta s/${money(state.maxAmount)}",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(18.dp))

                        CostsCard(
                            valor = state.valorRecarga,
                            comision = state.comision,
                            puntos = state.puntosARecargar
                        )

                        Spacer(Modifier.height(16.dp))

                        InfoBoxLikeGuarantee(
                            text = "1 punto equivale a S/ 1",
                            borderColor = stepBlueText,
                            iconColor = stepBlueText
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(130.dp))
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
private fun PointsRechargeHeader(
    step: Int,
    totalSteps: Int,
    onBack: () -> Unit
) {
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
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun RechargeMoneyInput(
    value: String,
    onValueChange: (String) -> Unit,
    borderColor: Color
) {
    BasicTextField(
        value = value,
        onValueChange = { onValueChange(sanitizeMoney(it)) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        textStyle = TextStyle(
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.outline,
            textAlign = TextAlign.Center
        ),
        singleLine = true,
        cursorBrush = SolidColor(MaterialTheme.colorScheme.onSurface),
        decorationBox = { innerTextField ->
            Box(
                modifier = Modifier
                    .width(240.dp)
                    .height(54.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .border(1.dp, borderColor, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "s/",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(Modifier.width(10.dp))

                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        if (value.isBlank()) {
                            Text(
                                text = "0.00",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.outline
                            )
                        }
                        innerTextField()
                    }
                }
            }
        }
    )
}

@Composable
private fun CostsCard(
    valor: Double,
    comision: Double,
    puntos: Int
) {
    val cs = MaterialTheme.colorScheme

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = cs.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {
            Text(
                text = "Costos",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = cs.onSurface
            )

            Spacer(Modifier.height(14.dp))

            CostRow(
                label = "Valor de recarga",
                value = "S/${money(valor)}",
                valueBold = false
            )

            Spacer(Modifier.height(10.dp))

            CostRow(
                label = "Comisión",
                value = "S/${money(comision)}",
                valueBold = true
            )

            Spacer(Modifier.height(10.dp))

            CostRow(
                label = "Puntos a recargar",
                value = "Pts $puntos",
                valueBold = false,
                valueColor = MaterialTheme.colorScheme.outline
            )
        }
    }
}

@Composable
private fun CostRow(
    label: String,
    value: String,
    valueBold: Boolean,
    valueColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
        Spacer(Modifier.weight(1f))
        Text(
            text = value,
            color = valueColor,
            fontSize = 14.sp,
            fontWeight = if (valueBold) FontWeight.ExtraBold else FontWeight.SemiBold
        )
    }
}

@Composable
private fun InfoBoxLikeGuarantee(
    text: String,
    borderColor: Color,
    iconColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(12.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

private fun sanitizeMoney(input: String): String {
    if (input.isBlank()) return ""
    val filtered = input.filter { it.isDigit() || it == '.' }
    val firstDot = filtered.indexOf('.')
    val normalized = if (firstDot >= 0) {
        val before = filtered.take(firstDot)
        val after = filtered.substring(firstDot + 1).replace(".", "")
        "$before.$after"
    } else filtered

    val parts = normalized.split('.')
    return when (parts.size) {
        1 -> parts[0]
        else -> parts[0] + "." + parts[1].take(2)
    }
}

private fun money(value: Double): String {
    return "%.2f".format(value)
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewPointsRechargeAmountScreen() {
    FortunaTheme {
        PointsRechargeAmountScreen(
            onBack = {},
            onCancel = {},
            onConfirmClick = {},
            state = PointsRechargeUiState(
                amountText = "500.00",
                showValidation = true,
                step = 1,
                totalSteps = 2
            ),
            onAmountChange = {},
            onDismissError = {}
        )
    }
}
