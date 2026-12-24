package com.fortuna.customerfortuna.features.profile.mydata

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.ui.components.CustomBackButton
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun MyDataScreen(
    onBack: () -> Unit,
    fullName: String = "Usuario",
    email: String = "correo@gmail.com",
    phone: String = "999 999 999",
    onEditEmail: () -> Unit = {},
    onEditPhone: () -> Unit = {}
) {
    val cs = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(10.dp))

        CustomBackButton(
            onClick = onBack,
            label = "Atrás"
        )

        Spacer(Modifier.height(22.dp))

        ProfileDataItem(
            icon = Icons.Outlined.Person,
            title = "Nombres y Apellidos",
            value = fullName,
            showEdit = false,
            onEdit = {}
        )

        Spacer(Modifier.height(18.dp))

        ProfileDataItem(
            icon = Icons.Outlined.Email,
            title = "Correo electrónico",
            value = email,
            // showEdit = true, // Comentado para no eliminar el código original
            showEdit = false,
            onEdit = onEditEmail
        )

        Spacer(Modifier.height(18.dp))

        ProfileDataItem(
            icon = Icons.Outlined.Phone,
            title = "Celular",
            value = phone,
            // showEdit = true, // Comentado para no eliminar el código original
            showEdit = false,
            onEdit = onEditPhone
        )
    }
}

@Composable
private fun ProfileDataItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String,
    showEdit: Boolean,
    onEdit: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = cs.onBackground,
            modifier = Modifier.size(22.dp)
        )

        Spacer(Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                color = cs.onBackground
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = cs.onBackground.copy(alpha = 0.70f)
            )
        }

        if (showEdit) {
            Icon(
                imageVector = Icons.Outlined.Edit,
                contentDescription = "Editar",
                tint = cs.onBackground,
                modifier = Modifier
                    .size(22.dp)
                    .clickable { onEdit() }
                    .padding(2.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyDataScreenPreview() {
    FortunaTheme {
        MyDataScreen(
            onBack = {}
        )
    }
}