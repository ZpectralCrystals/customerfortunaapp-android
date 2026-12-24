package com.fortuna.customerfortuna.features.auth.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.components.CustomButton
import com.fortuna.customerfortuna.ui.components.CustomLabel
import com.fortuna.customerfortuna.ui.components.CustomSelectField
import com.fortuna.customerfortuna.ui.components.SegmentedProgressBar
import com.fortuna.customerfortuna.ui.components.RegisterSuccessDialog
import com.fortuna.customerfortuna.ui.components.ErrorDialog
import com.fortuna.customerfortuna.ui.theme.FortunaTheme
import com.fortuna.customerfortuna.ui.theme.stepActiveColor
import com.fortuna.customerfortuna.ui.theme.stepInactiveColor

@Composable
fun ValidateIdentityScreen(
    step: Int,
    totalSteps: Int,
    dni: String,
    nombres: String,
    apellidos: String,
    ocupacion: String,
    estadoCivil: String,
    gradoInstruccion: String,
    comoConociste: String,
    domicilio: String,
    empresa: String,
    ingresoMensual: String,
    diaCuota: String,

    // 🚨 PARÁMETROS PARA MANEJO DE POPUPS
    showError: Boolean,
    errorMessage: String,
    showSuccess: Boolean,
    onDismissError: () -> Unit,
    onSuccessGoHome: () -> Unit,

    onBack: () -> Unit,
    onConfirm: () -> Unit,
    departamentos: List<String>,
    provincias: List<String>,
    distritos: List<String>,
    departamentoPicked: String,
    provinciaPicked: String,
    distritoPicked: String,
    isLoadingUbigeo: Boolean,
    onIngresoMensualChange: (String) -> Unit,
    onEmpresaChange: (String) -> Unit,
    onDiaCuotaSelected: (String) -> Unit,
    onDepartamentoSelected: (String) -> Unit,
    onProvinciaSelected: (String) -> Unit,
    onDistritoSelected: (String) -> Unit,
    onOcupacionChange: (String) -> Unit,
    onEstadoCivilSelected: (String) -> Unit,
    onGradoInstruccionSelected: (String) -> Unit,
    onComoConocisteSelected: (String) -> Unit,
    onDomicilioChange: (String) -> Unit
) {
    val cs = MaterialTheme.colorScheme

    // ✅ Listas actualizadas según la imagen de referencia
    val estadosCiviles = listOf(
        "SOLTERO",
        "CASADO",
        "CONVIVIENTE"
    )

    val grados = listOf(
        "PRIMARIA",
        "SECUNDARIA",
        "TECNICO PROFESIONAL",
        "SUPERIOR COMPLETO",
        "SUPERIOR INCOMPLETO"
    )

    val canales = listOf(
        "WEB DE FORTUNA",
        "RECOMENDACION",
        "LETRERO DE FORTUNA",
        "FACEBOOK",
        "INSTAGRAM",
        "GOOGLE",
        "LINKEDIN",
        "CORREO ELECTRONICO",
        "TELEVISION Y RADIO",
        "PERIODICOS Y REVISTAS"
    )

    // Días del 1 al 30
    val dias = (1..30).map { it.toString() }

    // Validación de estado habilitado para el botón
    val canConfirm by remember(
        dni, nombres, apellidos, ocupacion, estadoCivil, gradoInstruccion,
        comoConociste, departamentoPicked, provinciaPicked, distritoPicked,
        domicilio, ingresoMensual, empresa, diaCuota
    ) {
        derivedStateOf {
            dni.isNotBlank() && nombres.isNotBlank() && apellidos.isNotBlank() &&
                    ocupacion.isNotBlank() && estadoCivil.isNotBlank() &&
                    gradoInstruccion.isNotBlank() && comoConociste.isNotBlank() &&
                    departamentoPicked.isNotBlank() && provinciaPicked.isNotBlank() &&
                    distritoPicked.isNotBlank() && domicilio.isNotBlank() &&
                    ingresoMensual.isNotBlank() && empresa.isNotBlank() && diaCuota.isNotBlank()
        }
    }

    Scaffold(
        containerColor = cs.background,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cs.background)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CustomBackButton(onClick = onBack, modifier = Modifier.heightIn(min = 36.dp))
                Spacer(Modifier.width(12.dp))
                SegmentedProgressBar(
                    modifier = Modifier.weight(1f),
                    step = step,
                    total = totalSteps,
                    active = stepActiveColor(),
                    inactive = stepInactiveColor()
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = "$step/$totalSteps",
                    color = cs.onSurfaceVariant,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cs.background)
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 16.dp)
            ) {
                CustomButton(
                    label = "Confirmar",
                    enabled = canConfirm && !isLoadingUbigeo,
                    onClick = onConfirm
                )
            }
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
                .imePadding()
        ) {
            Spacer(Modifier.height(26.dp))
            Text(
                text = "Valida tu identidad",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = cs.onBackground
            )

            Spacer(Modifier.height(24.dp))

            // Campos de solo lectura (DNI, Nombres, Apellidos)
            listOf(
                "Documentos de identidad (DNI)" to dni,
                "Nombres" to nombres,
                "Apellidos" to apellidos
            ).forEach { (label, value) ->
                CustomLabel(
                    title = label,
                    placeholder = "",
                    value = value,
                    onValueChange = {},
                    enabled = false,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(16.dp))
            }

            // ✅ Actualizado: Placeholder "Escribe tu ocupación"
            CustomLabel(
                title = "Ocupación",
                placeholder = "Escribe tu ocupación",
                value = ocupacion,
                onValueChange = onOcupacionChange,
                enabled = !isLoadingUbigeo,
                imeAction = ImeAction.Next,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // ✅ Actualizado: Opciones de Estado Civil
            CustomSelectField(
                title = "Estado civil",
                value = estadoCivil,
                placeholder = "Seleccionar",
                options = estadosCiviles,
                onSelect = onEstadoCivilSelected
            )

            Spacer(Modifier.height(16.dp))

            // ✅ Actualizado: Opciones de Grado de Instrucción
            CustomSelectField(
                title = "Grado de instrucción",
                value = gradoInstruccion,
                placeholder = "Seleccionar",
                options = grados,
                onSelect = onGradoInstruccionSelected
            )

            Spacer(Modifier.height(16.dp))

            // ✅ Actualizado: Opciones de Canales
            CustomSelectField(
                title = "¿Cómo nos conociste?",
                value = comoConociste,
                placeholder = "Seleccionar",
                options = canales,
                onSelect = onComoConocisteSelected
            )

            Spacer(Modifier.height(24.dp))

            CustomLabel(
                title = "Ingreso Mensual",
                placeholder = "Escribe el monto",
                value = ingresoMensual,
                onValueChange = onIngresoMensualChange,
                enabled = !isLoadingUbigeo,
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // ✅ Actualizado: Label "Empresa donde trabaja"
            CustomLabel(
                title = "Empresa donde trabaja",
                placeholder = "Nombre de la empresa",
                value = empresa,
                onValueChange = onEmpresaChange,
                enabled = !isLoadingUbigeo,
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // ✅ Actualizado: Días del 1 al 30
            CustomSelectField(
                title = "¿Qué día del mes le gustaría pagar su cuota?",
                value = diaCuota,
                placeholder = "Seleccionar",
                options = dias,
                onSelect = onDiaCuotaSelected
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "Domicilio según DNI",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = cs.onBackground
            )

            Spacer(Modifier.height(24.dp))

            CustomSelectField(
                title = "Departamento según DNI",
                value = departamentoPicked,
                placeholder = "Seleccionar",
                options = departamentos,
                onSelect = onDepartamentoSelected
            )

            Spacer(Modifier.height(16.dp))

            CustomSelectField(
                title = "Provincia según DNI",
                value = provinciaPicked,
                placeholder = "Seleccionar",
                options = provincias,
                onSelect = onProvinciaSelected
            )

            Spacer(Modifier.height(16.dp))

            CustomSelectField(
                title = "Distrito según DNI",
                value = distritoPicked,
                placeholder = "Seleccionar",
                options = distritos,
                onSelect = onDistritoSelected
            )

            Spacer(Modifier.height(16.dp))

            CustomLabel(
                title = "Domicilio según DNI",
                placeholder = "Escribe la dirección",
                value = domicilio,
                onValueChange = onDomicilioChange,
                enabled = !isLoadingUbigeo,
                imeAction = ImeAction.Done,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))
        }
    }

    // 🚨 MANEJO DE POPUPS (DIALOGS) A NIVEL DE PANTALLA
    ErrorDialog(
        show = showError,
        onDismiss = onDismissError,
        onGoHome = onDismissError,
        message = errorMessage
    )

    RegisterSuccessDialog(
        visible = showSuccess,
        name = nombres.split(" ").firstOrNull() ?: "Usuario",
        onGoHome = onSuccessGoHome
    )
}

@Preview(showBackground = true)
@Composable
fun ValidateIdentityScreenPreview() {
    FortunaTheme {
        ValidateIdentityScreen(
            step = 5,
            totalSteps = 5,
            dni = "12345678",
            nombres = "Juan",
            apellidos = "Pérez",
            ocupacion = "",
            estadoCivil = "",
            gradoInstruccion = "",
            comoConociste = "",
            domicilio = "",
            empresa = "",
            ingresoMensual = "",
            diaCuota = "",

            showError = false,
            errorMessage = "",
            showSuccess = false,
            onDismissError = {},
            onSuccessGoHome = {},

            onBack = {},
            onConfirm = {},
            departamentos = listOf("Lima", "Arequipa"),
            provincias = listOf("Lima"),
            distritos = listOf("Miraflores"),
            departamentoPicked = "",
            provinciaPicked = "",
            distritoPicked = "",
            isLoadingUbigeo = false,
            onIngresoMensualChange = {},
            onEmpresaChange = {},
            onDiaCuotaSelected = {},
            onDepartamentoSelected = {},
            onProvinciaSelected = {},
            onDistritoSelected = {},
            onOcupacionChange = {},
            onEstadoCivilSelected = {},
            onGradoInstruccionSelected = {},
            onComoConocisteSelected = {},
            onDomicilioChange = {}
        )
    }
}