package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarVisuals
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class FortunaSnackType {
    SUCCESS, ERROR, INFO
}

data class FortunaSnack(
    val message: String,
    val type: FortunaSnackType = FortunaSnackType.SUCCESS
)

@Composable
fun FortunaSnackbarHost(
    hostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    SnackbarHost(
        hostState = hostState,
        modifier = modifier.padding(horizontal = 16.dp, vertical = 12.dp),
        snackbar = { data ->
            val visuals = data.visuals
            val snack = (visuals as? FortunaSnackbarVisuals)?.snack
                ?: FortunaSnack(message = visuals.message, type = FortunaSnackType.INFO)

            FortunaSnackbar(snack = snack)
        }
    )
}

class FortunaSnackbarVisuals(
    val snack: FortunaSnack,
    override val actionLabel: String? = null,
    override val withDismissAction: Boolean = false,
    override val duration: SnackbarDuration = SnackbarDuration.Short
) : SnackbarVisuals {
    override val message: String get() = snack.message
}

@Composable
private fun FortunaSnackbar(
    snack: FortunaSnack
) {
    val cs = MaterialTheme.colorScheme

    val (bg, fg, icon) = when (snack.type) {
        FortunaSnackType.SUCCESS ->
            Triple(cs.secondaryContainer, cs.onSecondaryContainer, Icons.Outlined.CheckCircle)

        FortunaSnackType.ERROR ->
            Triple(cs.errorContainer, cs.onErrorContainer, Icons.Outlined.ErrorOutline)

        FortunaSnackType.INFO ->
            Triple(cs.secondaryContainer, cs.onSecondaryContainer, Icons.Outlined.Info)
    }

    Surface(
        color = bg,
        contentColor = fg,
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 0.dp,
        shadowElevation = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = fg,
                modifier = Modifier.size(26.dp)
            )
            Spacer(Modifier.width(12.dp))
            Text(
                text = snack.message,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

suspend fun SnackbarHostState.showFortunaSnack(
    snack: FortunaSnack
) {
    this.showSnackbar(
        FortunaSnackbarVisuals(snack = snack)
    )
}
