package com.fortuna.customerfortuna.ui.components

import android.content.Context
import android.webkit.WebView
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import java.io.BufferedReader
import java.io.InputStreamReader

// --- 1. CONTROLADOR ---
class TermsAndConditionsDialogController {
    var isVisible by mutableStateOf(false)
        private set
    var title by mutableStateOf("")
        private set
    var content by mutableStateOf("")
        private set
    var isHtml by mutableStateOf(false)
        private set

    fun showHtml(title: String, htmlContent: String) {
        this.title = title
        this.content = htmlContent
        this.isHtml = true
        this.isVisible = true
    }

    fun show(title: String, content: String) {
        this.title = title
        this.content = content
        this.isHtml = false
        this.isVisible = true
    }

    fun dismiss() {
        isVisible = false
    }
}

@Composable
fun rememberTermsAndConditionsDialogController(): TermsAndConditionsDialogController {
    return remember { TermsAndConditionsDialogController() }
}

// --- 2. EL DIÁLOGO VISUAL (SOLO LECTURA) ---
@Composable
fun TermsAndConditionsDialog(controller: TermsAndConditionsDialogController) {
    if (controller.isVisible) {
        val cs = MaterialTheme.colorScheme

        Dialog(
            onDismissRequest = { controller.dismiss() },
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                dismissOnClickOutside = true
            )
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                shape = MaterialTheme.shapes.large,
                color = cs.surface
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // HEADER
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = controller.title,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = cs.onSurface
                        )
                        IconButton(onClick = { controller.dismiss() }) {
                            Text(text = "✕", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = cs.onSurfaceVariant)
                        }
                    }

                    HorizontalDivider(color = cs.outlineVariant.copy(alpha = 0.5f))

                    // BODY
                    Box(modifier = Modifier.weight(1f)) {
                        if (controller.isHtml) {
                            AndroidView(
                                factory = { context ->
                                    WebView(context).apply {
                                        settings.defaultFontSize = 14
                                    }
                                },
                                update = { webView ->
                                    webView.loadDataWithBaseURL(null, controller.content, "text/html", "UTF-8", null)
                                },
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                                    .padding(horizontal = 20.dp, vertical = 16.dp)
                            ) {
                                Text(
                                    text = controller.content,
                                    fontSize = 14.sp,
                                    lineHeight = 20.sp,
                                    color = cs.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- 3. CHECKBOX CON DOS ENLACES ---
@Composable
fun LegalCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    onPrivacyClick: () -> Unit,
    onTermsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cs = MaterialTheme.colorScheme
    val brandBlack = Color(0xFF1F2937)

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = brandBlack,
                uncheckedColor = Color.Gray,
                checkmarkColor = Color.White
            )
        )

        Spacer(modifier = Modifier.width(8.dp))

        val legalLinkStyles = TextLinkStyles(
            style = SpanStyle(
                color = cs.primary,
                fontWeight = FontWeight.Bold,
                textDecoration = TextDecoration.Underline
            )
        )

        val annotatedString = buildAnnotatedString {
            append("Doy mi consentimiento para el procesamiento de mis datos personales de acuerdo con la ")

            withLink(
                LinkAnnotation.Clickable(
                    tag = "privacy",
                    styles = legalLinkStyles,
                    linkInteractionListener = { onPrivacyClick() }
                )
            ) {
                append("Política de Privacidad")
            }

            append(" y los ")

            withLink(
                LinkAnnotation.Clickable(
                    tag = "terms",
                    styles = legalLinkStyles,
                    linkInteractionListener = { onTermsClick() }
                )
            ) {
                append("Términos y Condiciones")
            }

            append(".")
        }

        Text(
            text = annotatedString,
            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF4B5563), lineHeight = 18.sp),
            modifier = Modifier.padding(top = 12.dp),
        )
    }
}

// --- UTILS ---
@Composable
fun rememberHtmlFromAssets(context: Context, fileName: String): String {
    return remember(fileName) {
        try {
            val sb = StringBuilder()
            val stream = context.assets.open(fileName)
            val reader = BufferedReader(InputStreamReader(stream, "UTF-8"))
            var line: String? = reader.readLine()
            while (line != null) {
                sb.appendLine(line)
                line = reader.readLine()
            }
            reader.close()
            sb.toString()
        } catch (e: Exception) {
            "<h1>Error</h1><p>No se pudieron cargar los términos.</p>"
        }
    }
}
