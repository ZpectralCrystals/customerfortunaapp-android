package com.fortuna.customerfortuna.features.main.requestLoan.screens.steps

import com.fortuna.customerfortuna.ui.components.CustomStepHeaderTopBar
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import com.fortuna.customerfortuna.ui.components.FortunaCheckbox
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun CurrentAddressScreen(
    uiState: CurrentAddressUiState,
    onBack: () -> Unit,

    onDepartmentClick: () -> Unit = {},
    onProvinceClick: () -> Unit = {},
    onDistrictClick: () -> Unit = {},

    onAddressChange: (String) -> Unit,
    onDeclaredChange: (Boolean) -> Unit,

    onDepartmentSelected: (String) -> Unit,
    onProvinceSelected: (String) -> Unit,
    onDistrictSelected: (String) -> Unit,

    onContinue: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    val gap14 = 14.dp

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
                    label = "Continuar",
                    enabled = uiState.canContinue && !uiState.isLoading,
                    onClick = onContinue,
                    trailingIcon = {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null
                        )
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
                text = "Domicilio Actual",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color = cs.onBackground
            )

            Spacer(Modifier.height(18.dp))

            CustomSelectField(
                title = "Departamento",
                value = uiState.department,
                placeholder = "Seleccionar",
                options = uiState.departamentos,
                enabled = !uiState.isLoading,
                onSelect = onDepartmentSelected
            )

            Spacer(Modifier.height(gap14))

            CustomSelectField(
                title = "Provincia",
                value = uiState.province,
                placeholder = if (uiState.department.isBlank()) "Selecciona departamento" else "Seleccionar",
                options = uiState.provincias,
                enabled = !uiState.isLoading && uiState.department.isNotBlank(),
                onSelect = onProvinceSelected
            )

            Spacer(Modifier.height(gap14))

            CustomSelectField(
                title = "Distrito",
                value = uiState.district,
                placeholder = if (uiState.province.isBlank()) "Selecciona provincia" else "Seleccionar",
                options = uiState.distritos,
                enabled = !uiState.isLoading && uiState.province.isNotBlank(),
                onSelect = onDistrictSelected
            )

            Spacer(Modifier.height(gap14))

            CustomLabel(
                title = "Domicilio actual",
                placeholder = "Escribe la dirección",
                value = uiState.address,
                onValueChange = onAddressChange,
                enabled = !uiState.isLoading,
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done
            )

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                FortunaCheckbox(
                    checked = uiState.isDeclared,
                    enabled = !uiState.isLoading,
                    onCheckedChange = { checked -> onDeclaredChange(checked) }
                )

                Spacer(Modifier.width(10.dp))

                Text(
                    text = "Declaro que mi domicilio es real y puede ser verificado.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = cs.onSurface,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CurrentAddressPreview() {
    FortunaTheme {
        CurrentAddressScreen(
            uiState = CurrentAddressUiState(
                department = "LIMA",
                province = "LIMA",
                district = "MIRAFLORES",
                address = "Av. Ejemplo 123",
                isDeclared = true,
                canContinue = true
            ),
            onBack = {},
            onAddressChange = {},
            onDeclaredChange = {},
            onDepartmentSelected = {},
            onProvinceSelected = {},
            onDistrictSelected = {},
            onContinue = {}
        )
    }
}
