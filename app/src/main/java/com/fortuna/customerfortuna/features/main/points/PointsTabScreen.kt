package com.fortuna.customerfortuna.features.main.points

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun PointsTabScreen(
    modifier: Modifier = Modifier,
    onRecargarPuntos: () -> Unit = {},
    onActualizarPlus: () -> Unit = {}
) {
    val cs = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(cs.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        OpportunityCard(onRecargarPuntos = onRecargarPuntos)
        //PlusCard(onActualizarPlus = onActualizarPlus)

        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun OpportunityCard(
    onRecargarPuntos: () -> Unit
) {
    var amount by remember { mutableStateOf("") }
    val cs = MaterialTheme.colorScheme
    val brandColor = MaterialTheme.colorScheme.primary

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(cs.surface)
            .border(2.dp, brandColor, RoundedCornerShape(22.dp))
    ) {
        HeaderBar(
            background = brandColor,
            iconRes = R.drawable.ic_star,
            text = "Préstamos sin evaluación"
        )

        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Fortuna Puntos",
                color = brandColor,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "¡Haz historial crediticio! Recarga puntos y úsalo como garantía para un crédito sin evaluaciones !",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 21.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(14.dp))

            Text(
                text = "Desde s/350.00 hasta s/5,000.00",
                color = MaterialTheme.colorScheme.outline,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            AmountInput(
                value = amount,
                onValueChange = { amount = sanitizeAmount(it) },
                modifier = Modifier.fillMaxWidth(0.86f)
            )

            Spacer(Modifier.height(26.dp))

            Text(
                text = "Beneficios",
                color = cs.onSurface,
                fontSize = 30.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(18.dp))

            BenefitRow(
                iconRes = R.drawable.ic_credit_score,
                text = "Ponte en verde en el sistema financiero."
            )
            Spacer(Modifier.height(18.dp))

            BenefitRow(
                iconRes = R.drawable.ic_bank_money,
                text = "Gana historial crediticio para que bancos, financieras, cajas y otras entidades te brinden créditos y mejores beneficios."
            )
            Spacer(Modifier.height(18.dp))

            BenefitRow(
                iconRes = R.drawable.ic_credit_report,
                text = "Recibe un reporte de deudas gratis al garantizar tu crédito con Fortuna Puntos."
            )

            Spacer(Modifier.height(26.dp))

            CustomButton(
                label = "RECARGA PUNTOS",
                onClick = onRecargarPuntos,
                enabled = true,
                containerColor = brandColor,
                contentColor = MaterialTheme.colorScheme.background
            )
        }
    }
}

@Composable
private fun PlusCard(
    onActualizarPlus: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val infoColor = MaterialTheme.colorScheme.secondary

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(cs.surface)
            .border(2.dp, infoColor, RoundedCornerShape(22.dp))
    ) {
        HeaderBar(
            background = infoColor,
            iconRes = R.drawable.ic_star,
            text = "Ten el control de tus deudas"
        )

        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Fortuna Plus",
                color = infoColor,
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Acumula puntos cada mes y úsalos cuando\nquieras para pagar tus préstamos.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 21.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(18.dp))

            Text(
                text = "S/19.90",
                color = cs.onSurface,
                fontSize = 42.sp,
                fontWeight = FontWeight.Black
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Suscripción mensual",
                color = MaterialTheme.colorScheme.outline,
                fontSize = 16.sp
            )

            Spacer(Modifier.height(26.dp))

            Text(
                text = "Beneficios",
                color = cs.onSurface,
                fontSize = 30.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(18.dp))

            BenefitRow(
                iconRes = R.drawable.ic_loan,
                text = "Úsalo como pago mínimo de tu préstamo."
            )
            Spacer(Modifier.height(18.dp))

            BenefitRow(
                iconRes = R.drawable.ic_money,
                text = "Úsalo para pagar tu préstamo en cualquier momento."
            )
            Spacer(Modifier.height(18.dp))

            BenefitRow(
                iconRes = R.drawable.ic_calendar,
                text = "Reprograma 1 mes de pago sin penalidad una vez al año, mínimo 3 meses seguidos de suscripción."
            )

            Spacer(Modifier.height(28.dp))

            CustomButton(
                label = "Actualizar a plus",
                onClick = onActualizarPlus,
                enabled = true,
                containerColor = MaterialTheme.colorScheme.onBackground,
                contentColor = MaterialTheme.colorScheme.background
            )
        }
    }
}

@Composable
private fun HeaderBar(
    background: Color,
    iconRes: Int,
    text: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(background)
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(26.dp)
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = text,
                color = MaterialTheme.colorScheme.background,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun AmountInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val cs = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(18.dp)

    Row(
        modifier = modifier
            .height(72.dp)
            .clip(shape)
            .border(2.dp, MaterialTheme.colorScheme.outlineVariant, shape)
            .background(cs.surface)
            .padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "s/",
            color = cs.onSurface,
            fontSize = 28.sp,
            fontWeight = FontWeight.Black
        )

        Spacer(Modifier.width(14.dp))

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            if (value.isBlank()) {
                Text(
                    text = "0.00",
                    color = MaterialTheme.colorScheme.outline,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = TextStyle(
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Medium
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun BenefitRow(
    iconRes: Int,
    text: String
) {
    Row(
        verticalAlignment = Alignment.Top,
        modifier = Modifier.fillMaxWidth()
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(36.dp)
        )
        Spacer(Modifier.width(14.dp))
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 18.sp,
            lineHeight = 22.sp
        )
    }
}

private fun sanitizeAmount(input: String): String {
    if (input.isBlank()) return ""

    val filtered = buildString(input.length) {
        input.forEach { ch ->
            if (ch.isDigit() || ch == '.') append(ch)
        }
    }

    val firstDot = filtered.indexOf('.')
    val normalized = if (firstDot >= 0) {
        val before = filtered.substring(0, firstDot)
        val after = filtered.substring(firstDot + 1).replace(".", "")
        "$before.$after"
    } else {
        filtered
    }

    val parts = normalized.split('.')
    return when (parts.size) {
        1 -> parts[0]
        else -> parts[0] + "." + parts[1].take(2)
    }
}

@Preview(
    name = "Points Tab",
    showBackground = true,
    backgroundColor = 0xFFFDFDFD,
    device = "spec:width=411dp,height=891dp,dpi=420"
)
@Composable
private fun PointsTabScreenPreview() {
    FortunaTheme {
        PointsTabScreen()
    }
}
