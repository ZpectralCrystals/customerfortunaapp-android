
package com.fortuna.customerfortuna.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.fortuna.customerfortuna.R
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

private data class ParsedErrorDialogContent(
    val title: String,
    val description: String,
    val illustrationDescription: String
)

private fun parseErrorDialogContent(message: String?): ParsedErrorDialogContent {
    val rawMessage = message?.trim().orEmpty()
    val defaultDescription = "Algo ha ocurrido, refresca la página o regresa más tarde"

    val httpRegex = Regex("""^(?:HTTP|Error del servidor:)\s*(\d{3})(?:\s*\n|\s*:\s*|\s+)?(.*)$""", RegexOption.DOT_MATCHES_ALL)
    val httpMatch = httpRegex.find(rawMessage)

    if (httpMatch != null) {
        val code = httpMatch.groupValues[1]
        val detail = httpMatch.groupValues[2].trim().ifBlank { defaultDescription }
        return ParsedErrorDialogContent(
            title = code,
            description = detail,
            illustrationDescription = "Error HTTP $code"
        )
    }

    return ParsedErrorDialogContent(
        title = "404",
        description = rawMessage.ifBlank { defaultDescription },
        illustrationDescription = "Error 404"
    )
}

@Composable
fun ErrorDialog(
    show: Boolean,
    onDismiss: () -> Unit,
    onGoHome: () -> Unit,
    message: String? = null
) {

    val cs = MaterialTheme.colorScheme
    val content = parseErrorDialogContent(message)

    if (!show) return

    Dialog(
        onDismissRequest = onDismiss,

        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {

        Card(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = cs.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = R.drawable.ic_404_illustration),
                    contentDescription = content.illustrationDescription,
                    modifier = Modifier
                        .size(180.dp)
                        .padding(bottom = 16.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = content.title,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = cs.onBackground,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = content.description,
                    fontSize = 16.sp,
                    color = cs.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onGoHome,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = cs.onBackground,
                        contentColor = cs.surface
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text("Ir al home", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ErrorDialogPreview() {
    FortunaTheme {
        ErrorDialog(
            show = true,
            onDismiss = {},
            onGoHome = {},
            message = "Tiene 500.0 puntos pendientes por activar"
        )
    }
}
