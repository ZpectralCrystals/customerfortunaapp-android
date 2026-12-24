package com.fortuna.customerfortuna.features.guarantee.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.features.guarantee.GuaranteeUiState
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomOutlinedButton
import com.fortuna.customerfortuna.ui.components.SegmentedProgressBar
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.stepActiveColor
import com.fortuna.customerfortuna.ui.theme.stepInactiveColor

@Composable
fun GuaranteeAmountScreen(
    onBack: () -> Unit,
    onGoRecharge: () -> Unit,
    state: GuaranteeUiState,
    onAmountChange: (String) -> Unit,
    onConfirmClick: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    val activeGreen = MaterialTheme.colorScheme.tertiary
    val stepBlueText = MaterialTheme.colorScheme.secondary
    val stepBlueBg = MaterialTheme.colorScheme.secondaryContainer

    val showValidation = state.showValidation
    val isValid = state.isValidAmount

    val borderColor = when {
        !showValidation -> MaterialTheme.colorScheme.outline
        isValid -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.error
    }

    val helperText: String? = when {
        !showValidation -> null
        isValid -> "Cuenta con suficientes puntos."
        else -> "No cuenta con saldo suficiente, recargue más puntos."
    }

    val helperColor = when {
        !showValidation -> MaterialTheme.colorScheme.onSurfaceVariant
        isValid -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.error
    }

    val confirmContainerColor = if (isValid) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.surfaceVariant
    val confirmContentColor = if (isValid) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onSurfaceVariant

    Scaffold(
        containerColor = cs.background,
        topBar = {
            GuaranteeHeader(
                step = 1,
                totalSteps =state.totalSteps,
                onBack = onBack,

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
                    label = "Continuar",
                    enabled = true,
                    onClick = onConfirmClick,
                    containerColor = confirmContainerColor,
                    contentColor = confirmContentColor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                )

                CustomOutlinedButton(
                    label = "Ir a Recargar",
                    onClick = onGoRecharge,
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
                            text = "Garantizar",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = cs.onSurface,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(6.dp))

                        Text(
                            text = "Puntos de garantía",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(14.dp))

                        GuaranteeInput(
                            value = state.amountText,
                            onValueChange = onAmountChange,
                            borderColor = borderColor
                        )

                        if (helperText != null) {
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = helperText,
                                color = helperColor,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(Modifier.height(18.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_points_coin),
                                contentDescription = null,
                                tint = Color.Unspecified,
                                modifier = Modifier.size(34.dp)
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(
                                text = "${state.userName} tus:",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 20.sp,
                                color = cs.onSurface
                            )
                        }

                        Spacer(Modifier.height(14.dp))

                        StatRow(
                            label = "Puntos disponibles:",
                            value = "${state.puntosDisponibles} pts",
                            labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            valueColor = cs.onSurface,
                            valueBold = true
                        )
                        Spacer(Modifier.height(10.dp))
                        StatRow(
                            label = "Puntos en garantía",
                            value = "${state.puntosEnGarantia} pts",
                            labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            valueColor = MaterialTheme.colorScheme.outline
                        )
                        Spacer(Modifier.height(10.dp))
                        StatRow(
                            label = "Puntos por activar",
                            value = "${state.puntosPorActivar} pts",
                            labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            valueColor = MaterialTheme.colorScheme.outline
                        )

                        Spacer(Modifier.height(18.dp))

                        InfoBox(
                            text = "1 punto equivale a S/ 1.00",
                            borderColor = stepBlueText,
                            iconColor = stepBlueText
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(110.dp))
        }
    }
}

@Composable
private fun GuaranteeHeader(
    step: Int,
    totalSteps: Int,
    onBack: () -> Unit,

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
private fun GuaranteeInput(
    value: String,
    onValueChange: (String) -> Unit,
    borderColor: Color
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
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
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        innerTextField()
                    }

                    Text(
                        text = "pts",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    )
}

@Composable
private fun StatRow(
    label: String,
    value: String,
    labelColor: Color,
    valueColor: Color,
    valueBold: Boolean = false
) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            color = labelColor,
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
private fun InfoBox(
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

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewGuaranteeAmountScreen() {
    FortunaTheme {
        GuaranteeAmountScreen(
            onBack = {},
            onGoRecharge = {},
            state = GuaranteeUiState(
                amountText = "500",
                puntosDisponibles = 1200,
                userName = "Martha"
            ),
            onAmountChange = {},
            onConfirmClick = {}
        )
    }
}