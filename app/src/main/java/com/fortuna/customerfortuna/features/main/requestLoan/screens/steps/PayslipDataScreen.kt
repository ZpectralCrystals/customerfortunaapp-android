package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.components.CustomSelectField
import com.fortuna.customerfortuna.ui.components.CustomStepHeaderTopBar
import com.fortuna.customerfortuna.ui.components.FortunaLoader
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun PayslipDataScreen(
    uiState: PayslipDataUiState,
    onBack: () -> Unit,
    onEmployerChange: (String) -> Unit,
    onBaseSalaryChange: (String) -> Unit,
    onOtherIncomeChange: (String) -> Unit,
    onPositionChange: (String) -> Unit,
    onPensionRegimeSelected: (String) -> Unit,
    onSectorSelected: (String) -> Unit,
    onDayChange: (String) -> Unit,
    onMonthChange: (String) -> Unit,
    onYearChange: (String) -> Unit,
    onNext: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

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
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    FortunaLoader(size = 64.dp)
                }
            } else {
                // 👉 DECISIÓN LIMPIA: Renderiza un formulario u otro, sin ensuciar la UI con ifs anidados.
                if (uiState.isFromReciboHonorarios) {
                    RhFormContent(
                        uiState = uiState,
                        onEmployerChange = onEmployerChange,
                        onBaseSalaryChange = onBaseSalaryChange,
                        onPositionChange = onPositionChange,
                        onSectorSelected = onSectorSelected,
                        onNext = onNext
                    )
                } else {
                    BoletaFormContent(
                        uiState = uiState,
                        onEmployerChange = onEmployerChange,
                        onBaseSalaryChange = onBaseSalaryChange,
                        onOtherIncomeChange = onOtherIncomeChange,
                        onPositionChange = onPositionChange,
                        onPensionRegimeSelected = onPensionRegimeSelected,
                        onSectorSelected = onSectorSelected,
                        onDayChange = onDayChange,
                        onMonthChange = onMonthChange,
                        onYearChange = onYearChange,
                        onNext = onNext
                    )
                }
            }
        }
    }
}

@Composable
private fun BoletaFormContent(
    uiState: PayslipDataUiState,
    onEmployerChange: (String) -> Unit,
    onBaseSalaryChange: (String) -> Unit,
    onOtherIncomeChange: (String) -> Unit,
    onPositionChange: (String) -> Unit,
    onPensionRegimeSelected: (String) -> Unit,
    onSectorSelected: (String) -> Unit,
    onDayChange: (String) -> Unit,
    onMonthChange: (String) -> Unit,
    onYearChange: (String) -> Unit,
    onNext: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val pensionOptions = listOf("AFP", "ONP", "NINGUNO")
    val sectorOptions = listOf("COMERCIO", "MINERIA", "CONSTRUCCION", "EDUCACION", "FINANCIERO", "TRANSPORTE", "GASTRONOMIA", "SALUD", "OTRO")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState())
            .imePadding()
    ) {
        Spacer(Modifier.height(24.dp))

        Text(
            text = "Datos de tu boleta",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = cs.onBackground
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Puede ser hasta 3 meses de antigüedad.",
            style = MaterialTheme.typography.bodyMedium,
            color = cs.onSurfaceVariant
        )

        Spacer(Modifier.height(24.dp))

        CustomLabel(title = "Empleador", placeholder = "Ingresa empleador", value = uiState.employer, onValueChange = onEmployerChange)
        Spacer(Modifier.height(16.dp))

        CustomLabel(title = "Sueldo Mensual (básico)", placeholder = "Ingresa monto", value = uiState.baseSalary, onValueChange = onBaseSalaryChange, keyboardType = KeyboardType.Number, imeAction = ImeAction.Next)
        Spacer(Modifier.height(16.dp))

        CustomLabel(title = "Otros ingresos (Bonos, viáticos y otros)", placeholder = "Ingresa monto", value = uiState.otherIncome, onValueChange = onOtherIncomeChange, keyboardType = KeyboardType.Number, imeAction = ImeAction.Next)
        Spacer(Modifier.height(16.dp))

        CustomLabel(title = "Cargo", placeholder = "Escribir cargo", value = uiState.position, onValueChange = onPositionChange, imeAction = ImeAction.Next)
        Spacer(Modifier.height(16.dp))

        CustomSelectField(title = "Régimen Pensionario", value = uiState.pensionRegime, placeholder = "Seleccionar régimen", options = pensionOptions, onSelect = onPensionRegimeSelected)
        Spacer(Modifier.height(16.dp))

        CustomSelectField(title = "Rubro", value = uiState.sector, placeholder = "Seleccionar rubro", options = sectorOptions, onSelect = onSectorSelected)
        Spacer(Modifier.height(24.dp))

        Text(text = "Fecha de ingreso según boleta", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = cs.onBackground)
        Spacer(Modifier.height(10.dp))

        val hasDateError = !uiState.error.isNullOrBlank()
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CustomLabel(title = "Día", placeholder = "", value = uiState.day, onValueChange = onDayChange, isError = hasDateError, keyboardType = KeyboardType.Number, modifier = Modifier.weight(1f))
            CustomLabel(title = "Mes", placeholder = "", value = uiState.month, onValueChange = onMonthChange, isError = hasDateError, keyboardType = KeyboardType.Number, modifier = Modifier.weight(1f))
            CustomLabel(title = "Año", placeholder = "", value = uiState.year, onValueChange = onYearChange, isError = hasDateError, keyboardType = KeyboardType.Number, imeAction = ImeAction.Done, modifier = Modifier.weight(1f))
        }

        if (hasDateError) {
            Spacer(Modifier.height(8.dp))
            Text(text = uiState.error.orEmpty(), color = cs.error, style = MaterialTheme.typography.bodySmall)
        }

        Spacer(Modifier.weight(1f))
        Spacer(Modifier.height(32.dp))

        CustomButton(label = "Siguiente", enabled = uiState.canContinue, onClick = onNext, trailingIcon = { Icon(Icons.AutoMirrored.Filled.ArrowForward, null) })
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun RhFormContent(
    uiState: PayslipDataUiState,
    onEmployerChange: (String) -> Unit,
    onBaseSalaryChange: (String) -> Unit,
    onPositionChange: (String) -> Unit,
    onSectorSelected: (String) -> Unit,
    onNext: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    val sectorOptions = listOf("COMERCIO", "MINERIA", "CONSTRUCCION", "EDUCACION", "FINANCIERO", "TRANSPORTE", "GASTRONOMIA", "SALUD", "OTRO")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState())
            .imePadding()
    ) {
        Spacer(Modifier.height(24.dp))

        Text(
            text = "Datos de tu RH",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = cs.onBackground
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Puede ser recibo por honorarios hasta 3 meses de antigüedad.",
            style = MaterialTheme.typography.bodyMedium,
            color = cs.onSurfaceVariant
        )

        Spacer(Modifier.height(24.dp))

        CustomLabel(title = "Empleador", placeholder = "Ingresa empleador", value = uiState.employer, onValueChange = onEmployerChange)
        Spacer(Modifier.height(16.dp))

        CustomLabel(title = "Ingreso mensual", placeholder = "Ingresa monto", value = uiState.baseSalary, onValueChange = onBaseSalaryChange, keyboardType = KeyboardType.Number, imeAction = ImeAction.Next)
        Spacer(Modifier.height(16.dp))

        CustomLabel(title = "Cargo o ocupación", placeholder = "Escribir cargo o ocupación", value = uiState.position, onValueChange = onPositionChange, imeAction = ImeAction.Next)
        Spacer(Modifier.height(16.dp))

        CustomSelectField(title = "Rubro", value = uiState.sector, placeholder = "Seleccionar rubro", options = sectorOptions, onSelect = onSectorSelected)

        Spacer(Modifier.weight(1f))
        Spacer(Modifier.height(32.dp))

        CustomButton(label = "Siguiente", enabled = uiState.canContinue, onClick = onNext, trailingIcon = { Icon(Icons.AutoMirrored.Filled.ArrowForward, null) })
        Spacer(Modifier.height(24.dp))
    }
}

// ==========================================
// PREVIEWS
// ==========================================

@Preview(showBackground = true)
@Composable
private fun PreviewPayslipBoleta() {
    FortunaTheme {
        PayslipDataScreen(
            uiState = PayslipDataUiState(
                isFromReciboHonorarios = false,
                employer = "LOS TRES OSITOS SAC",
                canContinue = true
            ),
            onBack = {}, onEmployerChange = {}, onBaseSalaryChange = {}, onOtherIncomeChange = {}, onPositionChange = {},
            onPensionRegimeSelected = {}, onSectorSelected = {}, onDayChange = {}, onMonthChange = {}, onYearChange = {}, onNext = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewPayslipRH() {
    FortunaTheme {
        PayslipDataScreen(
            uiState = PayslipDataUiState(
                isFromReciboHonorarios = true,
                employer = "SONIA VILLANUEVA",
                canContinue = true
            ),
            onBack = {}, onEmployerChange = {}, onBaseSalaryChange = {}, onOtherIncomeChange = {}, onPositionChange = {},
            onPensionRegimeSelected = {}, onSectorSelected = {}, onDayChange = {}, onMonthChange = {}, onYearChange = {}, onNext = {}
        )
    }
}
