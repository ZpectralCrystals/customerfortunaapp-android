package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomSelectField(
    title: String,
    value: String,
    placeholder: String,
    options: List<String>,
    enabled: Boolean = true,
    isError: Boolean = false,
    errorMessage: String? = null,
    onSelect: (String) -> Unit
) {
    val cs = MaterialTheme.colorScheme
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {

        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = cs.onSurface
        )

        Spacer(Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { if (enabled) expanded = !expanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = value,
                onValueChange = {},
                readOnly = true,
                enabled = enabled,
                isError = isError,
                singleLine = true,
                placeholder = {
                    Text(
                        text = placeholder,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                modifier = Modifier
                    .fillMaxWidth()

                    .menuAnchor(
                        type = ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                        enabled = enabled
                    ),
                shape = RoundedCornerShape(12.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = cs.outline,
                    unfocusedBorderColor = cs.outline,
                    errorBorderColor = cs.error,

                    focusedLabelColor = cs.onSurfaceVariant,
                    unfocusedLabelColor = cs.onSurfaceVariant,
                    errorLabelColor = cs.error,

                    focusedContainerColor = cs.background,
                    unfocusedContainerColor = cs.background,
                    disabledContainerColor = cs.background
                )
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(cs.surfaceContainerLow)
            ) {
                options.forEach { opt ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = opt,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        onClick = {
                            onSelect(opt)
                            expanded = false
                        },
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    )
                }
            }
        }

        if (isError && !errorMessage.isNullOrBlank()) {
            Spacer(Modifier.height(6.dp))
            Text(
                text = errorMessage,
                color = cs.error,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CustomSelectFieldPreview() {
    FortunaTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            CustomSelectField(
                title = "Estado Civil",
                value = "Soltero",
                placeholder = "Selecciona una opción",
                options = listOf("Soltero", "Casado", "Divorciado", "Viudo"),
                onSelect = {}
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomSelectField(
                title = "Grado de Instrucción",
                value = "",
                placeholder = "Selecciona tu grado",
                options = listOf("Primaria", "Secundaria", "Técnico", "Universitario"),
                isError = true,
                errorMessage = "Este campo es requerido",
                onSelect = {}
            )
        }
    }
}
