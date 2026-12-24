package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ChipColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun LoanStatusCard(
    modifier: Modifier = Modifier,
    title: String,
    status: String,
    dueDate: String,
    onGuaranteeWithPoints: () -> Unit,
    onCardClick: () -> Unit = {}
) {
    val showButton = shouldShowGuaranteeButton(status)
    val chipConfig = getLoanStatusUiConfig(status)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onCardClick() },
        shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder(),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Estado:",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    AssistChip(
                        onClick = {},
                        label = {
                            Text(
                                text = status,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = chipConfig.colors,
                        border = chipConfig.border,
                        shape = RoundedCornerShape(200.dp),
                        leadingIcon = {
                            chipConfig.iconRes?.let {
                                Icon(
                                    painter = painterResource(id = it),
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    )
                }

                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Ver detalle",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Vencimiento:",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = dueDate,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (showButton) {
                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = onGuaranteeWithPoints,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.onBackground,
                        contentColor = MaterialTheme.colorScheme.background
                    ),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(22.dp),
                    contentPadding = PaddingValues(vertical = 12.dp)
                ) {
                    Text(
                        text = "Garantizar con puntos",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

private data class LoanStatusChipConfig(
    val colors: ChipColors,
    val iconRes: Int? = null,
    val border: BorderStroke? = null
)

private fun shouldShowGuaranteeButton(status: String): Boolean {
    return when (status) {
        "RATIFICADO",
        "EN RATIFICACION",
        "DESEMBOLSADO",
        "VIGENTE",
        "VENCIDO"-> false
        else -> true
    }
}

@Composable
private fun getLoanStatusUiConfig(status: String): LoanStatusChipConfig {
    val normalizedStatus = status.trim().lowercase()
    val colorScheme = MaterialTheme.colorScheme

    return when {
        normalizedStatus.contains("vigente") -> LoanStatusChipConfig(
            colors = AssistChipDefaults.assistChipColors(
                containerColor = Color(0xFFF3FFF7),
                labelColor = Color(0xFF22A55A),
                leadingIconContentColor = Color(0xFF22A55A)
            ),
            border = BorderStroke(1.dp, Color(0xFF22A55A))
        )
        normalizedStatus.contains("vencido") -> LoanStatusChipConfig(
            colors = AssistChipDefaults.assistChipColors(
                containerColor = Color(0xFFFFF5F5),
                labelColor = Color(0xFFFF4C3B),
                leadingIconContentColor = Color(0xFFFF4C3B)
            ),
            border = BorderStroke(1.dp, Color(0xFFFF4C3B))
        )
        normalizedStatus.contains("no califica") -> LoanStatusChipConfig(
            colors = AssistChipDefaults.assistChipColors(
                containerColor = colorScheme.error,
                labelColor = colorScheme.onError,
                leadingIconContentColor = colorScheme.onError
            ),
            iconRes = R.drawable.ic_user_unfollow
        )
        normalizedStatus.contains("en ratificacion") -> LoanStatusChipConfig(
            colors = AssistChipDefaults.assistChipColors(
                containerColor = Color(0xFF717E8A),
                labelColor = Color.White,
                leadingIconContentColor = Color.White
            ),
            iconRes = R.drawable.ic_loader
        )
        normalizedStatus.contains("ratificado") -> LoanStatusChipConfig(
            colors = AssistChipDefaults.assistChipColors(
                containerColor = Color(0xFFA3AAB2),
                labelColor = Color.White,
                leadingIconContentColor = Color.White
            ),
            iconRes = R.drawable.ic_check_double
        )
        normalizedStatus.contains("desembolsado") -> LoanStatusChipConfig(
            colors = AssistChipDefaults.assistChipColors(
                containerColor = colorScheme.primary,
                labelColor = colorScheme.onPrimary,
                leadingIconContentColor = colorScheme.onPrimary
            ),
            iconRes = R.drawable.ic_check_double
        )
        else -> LoanStatusChipConfig(
            colors = AssistChipDefaults.assistChipColors()
        )
    }
}


@Preview(showBackground = true, name = "RATIFICADO")
@Composable
private fun LoanStatusCardEnDesembolsoPreview() {
    FortunaTheme {
        LoanStatusCard(
            title = "Mi préstamo",
            status = "RATIFICADO",
            dueDate = "25/04/2026",
            onGuaranteeWithPoints = {}
        )
    }
}

@Preview(showBackground = true, name = "EN RATIFICACION")
@Composable
private fun LoanStatusCardEnRatificacionPreview() {
    FortunaTheme {
        LoanStatusCard(
            title = "Mi préstamo",
            status = "EN RATIFICACION",
            dueDate = "25/04/2026",
            onGuaranteeWithPoints = {}
        )
    }
}

@Preview(showBackground = true, name = "DESEMBOLSADO")
@Composable
private fun LoanStatusCardDesembolsadoPreview() {
    FortunaTheme {
        LoanStatusCard(
            title = "Mi préstamo",
            status = "DESEMBOLSADO",
            dueDate = "25/04/2026",
            onGuaranteeWithPoints = {}
        )
    }
}

@Preview(showBackground = true, name = "VIGENTE")
@Composable
private fun LoanStatusCardVigentePreview() {
    FortunaTheme {
        LoanStatusCard(
            title = "Mi préstamo",
            status = "VIGENTE",
            dueDate = "25/04/2026",
            onGuaranteeWithPoints = {}
        )
    }
}

@Preview(showBackground = true, name = "VENCIDO")
@Composable
private fun LoanStatusCardVencidoPreview() {
    FortunaTheme {
        LoanStatusCard(
            title = "Mi préstamo",
            status = "VENCIDO",
            dueDate = "25/04/2026",
            onGuaranteeWithPoints = {}
        )
    }
}
@Preview(showBackground = true, name = "NO CALIFICA")
@Composable
private fun LoanStatusCardNoCalificaPreview() {
    FortunaTheme {
        LoanStatusCard(
            title = "Mi préstamo",
            status = "NO CALIFICA",
            dueDate = "25/04/2026",
            onGuaranteeWithPoints = {}
        )
    }
}

