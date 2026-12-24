package com.fortuna.customerfortuna.features.main.requestLoan.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.StatusColors
import com.fortuna.domain.model.LaborValidationOption

@Composable
fun LaborValidationScreen(
    onBack: () -> Unit,
    onOptionSelected: (LaborValidationOption) -> Unit
) {
    val cs = MaterialTheme.colorScheme

    Scaffold(containerColor = cs.background) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            BackPillButton(
                text = "Atrás",
                onClick = onBack
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "Validación Laboral",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = cs.onBackground
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Elija una opción para validar su actividad laboral.",
                style = MaterialTheme.typography.bodyLarge,
                color = cs.onSurfaceVariant
            )

            Spacer(Modifier.height(32.dp))

            LaborOptionCard(
                title = "Boleta",
                description = "Boleta de pago brindado por la empresa\ndonde trabaja.",
                onClick = { onOptionSelected(LaborValidationOption.BOLETA) }
            )

            Spacer(Modifier.height(16.dp))

            LaborOptionCard(
                title = "Recibo por Honorarios",
                description = "Recibito emitido a terceros por los\nservicios que presta.",
                onClick = { onOptionSelected(LaborValidationOption.RECIBO_HONORARIOS) }
            )

            Spacer(Modifier.height(16.dp))

            LaborOptionCard(
                title = "Ninguno",
                description = "No cuenta con boletas ni recibo por\nhonorarios.",
                onClick = { onOptionSelected(LaborValidationOption.NINGUNO) }
            )
        }
    }
}

@Composable
private fun BackPillButton(
    text: String,
    onClick: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    Surface(
        shape = RoundedCornerShape(50),
        color = cs.surface,
        border = BorderStroke(1.dp, cs.outlineVariant),
        modifier = Modifier
            .wrapContentWidth()
            .height(40.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                tint = cs.onSurface,
                modifier = Modifier.padding(end = 8.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                color = cs.onSurface
            )
        }
    }
}

@Composable
private fun LaborOptionCard(
    title: String,
    description: String,
    onClick: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(12.dp)

    val accent = StatusColors.Indigo
    val accentBg = StatusColors.IndigoBackground

    Surface(
        shape = shape,
        color = accentBg,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 24.sp
                    ),
                    color = accent
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = cs.onSurfaceVariant
                )
            }

            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = cs.onSurface
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LaborValidationScreenPreview() {
    FortunaTheme {
        LaborValidationScreen(onBack = {}, onOptionSelected = {})
    }
}