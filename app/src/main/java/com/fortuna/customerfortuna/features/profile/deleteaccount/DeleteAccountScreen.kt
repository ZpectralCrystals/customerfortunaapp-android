package com.fortuna.customerfortuna.features.profile.deleteaccount

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.fortuna.customerfortuna.ui.components.DeleteAccountBlockedDialog
import com.fortuna.customerfortuna.ui.components.DeleteAccountConfirmationDialog
import com.fortuna.customerfortuna.ui.theme.FortunaTheme

@Composable
fun DeleteAccountScreen(
    onCancel: () -> Unit,
    onDeleted: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val userId by viewModel.userId.collectAsState()

    DeleteAccountScreenContent(
        uiState = uiState,
        onCancel = onCancel,
        onDeleted = onDeleted,
        onConfirmDelete = { viewModel.deleteAccount(userId.orEmpty()) },
        onClearError = viewModel::clearError
    )
}

@Composable
private fun DeleteAccountScreenContent(
    uiState: DeleteAccountUiState,
    onCancel: () -> Unit,
    onDeleted: () -> Unit,
    onConfirmDelete: () -> Unit,
    onClearError: () -> Unit
) {
    var showConfirmDialog by rememberSaveable { mutableStateOf(true) }
    var showInfoDialog by rememberSaveable { mutableStateOf(false) }
    var infoMessage by rememberSaveable { mutableStateOf<String?>(null) }

    LaunchedEffect(uiState.success) {
        if (uiState.success) {
            onDeleted()
        }
    }

    LaunchedEffect(uiState.errorMessage) {
        val message = uiState.errorMessage ?: return@LaunchedEffect
        if (SettingsViewModel.isDeleteBlockedMessage(message)) {
            showConfirmDialog = false
            showInfoDialog = true
            infoMessage = message
            onClearError()
        }
    }

    if (showConfirmDialog) {
        DeleteAccountConfirmationDialog(
            isLoading = uiState.isLoading,
            errorMessage = uiState.errorMessage?.takeIf {
                !SettingsViewModel.isDeleteBlockedMessage(it)
            },
            onDismiss = onCancel,
            onConfirmDelete = onConfirmDelete
        )
    }

    if (showInfoDialog && !infoMessage.isNullOrBlank()) {
        DeleteAccountBlockedDialog(
            message = infoMessage.orEmpty(),
            onDismiss = {
                showInfoDialog = false
                onCancel()
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DeleteAccountScreenPreview() {
    FortunaTheme {
        DeleteAccountScreenContent(
            uiState = DeleteAccountUiState(isLoading = false),
            onCancel = {},
            onDeleted = {},
            onConfirmDelete = {},
            onClearError = {}
        )
    }
}
