package io.github.nyasanchez.lexi.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import io.github.nyasanchez.lexi.R
import io.github.nyasanchez.lexi.data.account.SyncStatus

/** Inicio de sesión opcional: sin cuenta, el progreso sigue guardándose en el teléfono. */
@Composable
internal fun AccountCard(
    state: AccountUiState,
    onSignIn: () -> Unit,
    onSignOut: () -> Unit,
) {
    val user = state.user
    Surface(shape = RoundedCornerShape(20.dp), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
        Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                stringResource(
                    when {
                        user != null -> R.string.account_signed_in
                        state.signedOut -> R.string.account_signed_out_title
                        else -> R.string.account_title
                    },
                ),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.semantics { heading() },
            )
            if (user == null) {
                Text(stringResource(if (state.signedOut) R.string.account_signed_out_description else R.string.account_description), style = MaterialTheme.typography.bodyMedium)
            } else {
                Text(user.name.ifBlank { user.email }, style = MaterialTheme.typography.titleMedium)
                if (user.name.isNotBlank()) {
                    Text(user.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Text(
                    stringResource(
                        when (state.sync) {
                            SyncStatus.SYNCED -> R.string.account_synced
                            SyncStatus.WAITING -> R.string.account_waiting
                            SyncStatus.IDLE, SyncStatus.SYNCING -> R.string.account_syncing
                        },
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            if (state.working) LinearProgressIndicator(Modifier.fillMaxWidth())
            if (state.failed) {
                Text(
                    stringResource(R.string.account_error),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                )
            }
            if (user == null) {
                Button(
                    onClick = onSignIn,
                    enabled = !state.working,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text(stringResource(R.string.account_sign_in), fontWeight = FontWeight.Bold)
                }
            } else {
                OutlinedButton(
                    onClick = onSignOut,
                    enabled = !state.working,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text(stringResource(R.string.account_sign_out), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

/** Va al final de Progreso, lejos de Cerrar sesión, para no pulsarlo por error. Siempre pide confirmación. */
@Composable
internal fun DeleteAccountAction(state: AccountUiState, onDeleteAccount: () -> Unit) {
    var confirmDelete by rememberSaveable { mutableStateOf(false) }
    // El avance y el error se repiten aquí porque la tarjeta de la cuenta queda fuera de la vista.
    var requested by rememberSaveable { mutableStateOf(false) }
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        if (requested && state.working) LinearProgressIndicator(Modifier.fillMaxWidth())
        if (requested && state.failed) {
            Text(
                stringResource(R.string.account_error),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
            )
        }
        TextButton(onClick = { confirmDelete = true }, enabled = !state.working) {
            Text(
                stringResource(R.string.account_delete),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text(stringResource(R.string.account_delete_title)) },
            text = { Text(stringResource(R.string.account_delete_description)) },
            confirmButton = {
                TextButton(onClick = { confirmDelete = false; requested = true; onDeleteAccount() }) {
                    Text(stringResource(R.string.account_delete_confirm), color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmDelete = false }) { Text(stringResource(R.string.account_cancel)) }
            },
        )
    }
}
