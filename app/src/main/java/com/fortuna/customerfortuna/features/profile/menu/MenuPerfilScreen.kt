package com.fortuna.customerfortuna.features.profile.menu

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun MenuPerfilScreen(
    userName: String,
    userEmail: String,
    onClose: () -> Unit,

    onMisDatos: () -> Unit,
    onCambiarContrasena: () -> Unit,
    onEliminarCuenta: () -> Unit,
    onCerrarSesion: () -> Unit
) {
    val cs = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .statusBarsPadding()
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Icon(
                imageVector = Icons.Outlined.Close,
                contentDescription = "Cerrar",
                modifier = Modifier
                    .size(28.dp)
                    .clickable { onClose() },
                tint = cs.onBackground
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Mi Perfil",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = cs.onBackground
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = userName,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
            color = cs.onBackground
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = userEmail,
            style = MaterialTheme.typography.bodyMedium,
            color = cs.onBackground.copy(alpha = 0.65f)
        )

        Spacer(Modifier.height(16.dp))

        ProfileRow(
            icon = Icons.Outlined.Person,
            text = "Mis Datos",
            onClick = onMisDatos,
            danger = false
        )

        /*ProfileRow(
            icon = Icons.Outlined.Lock,
            text = "Cambiar mi contraseña",
            onClick = onCambiarContrasena,
            danger = false
        )*/

        ProfileRow(
            icon = Icons.Outlined.Delete,
            text = "Eliminar mi cuenta",
            onClick = onEliminarCuenta,
            danger = true
        )

        Spacer(Modifier.weight(1f))

        ProfileRow(
            icon = Icons.AutoMirrored.Outlined.Logout,
            text = "Cerrar sesión",
            onClick = onCerrarSesion,
            danger = false,
            showChevron = false
        )

        Spacer(Modifier.height(18.dp))
    }
}

@Composable
private fun ProfileRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    onClick: () -> Unit,
    danger: Boolean,
    showChevron: Boolean = true
) {
    val cs = MaterialTheme.colorScheme
    val tint = if (danger) cs.error else cs.onBackground

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(22.dp)
        )

        Spacer(Modifier.width(14.dp))

        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = tint,
            modifier = Modifier.weight(1f)
        )

        if (showChevron) {
            Text(
                text = "›",
                style = MaterialTheme.typography.headlineSmall,
                color = tint.copy(alpha = 0.8f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MenuPerfilScreenPreview() {
    FortunaTheme {
        MenuPerfilScreen(
            userName = "Juan Pérez",
            userEmail = "juan.perez@example.com",
            onClose = {},
            onMisDatos = {},
            onCambiarContrasena = {},
            onEliminarCuenta = {},
            onCerrarSesion = {}
        )
    }
}
