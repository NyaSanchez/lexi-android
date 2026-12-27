package io.github.nyasanchez.lexi.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import io.github.nyasanchez.lexi.R
import java.time.LocalDate

/** Una opción de la lista desplegable. Las que no están disponibles se muestran, pero no se pueden elegir. */
internal data class ComboOption(
    val title: String,
    val detail: String,
    val enabled: Boolean = true,
    /** Explicación para lectores de pantalla, por ejemplo por qué está bloqueada. */
    val state: String? = null,
)

/** Lista desplegable que muestra la opción elegida y, al pulsarla, las demás. */
@Composable
internal fun ComboBox(
    label: String,
    options: List<ComboOption>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    tag: String,
    modifier: Modifier = Modifier,
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val shape = RoundedCornerShape(14.dp)
    val current = options.getOrNull(selectedIndex) ?: return
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            val menuWidth = maxWidth
            Surface(
                shape = shape,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.clip(shape)
                        .clickable(role = Role.DropdownList, onClickLabel = label) { expanded = true }
                        .testTag(tag)
                        .heightIn(min = 64.dp)
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    ComboText(current, Modifier.weight(1f))
                    Icon(
                        painterResource(R.drawable.ic_arrow_drop_down),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }, modifier = Modifier.width(menuWidth)) {
                options.forEachIndexed { index, option ->
                    DropdownMenuItem(
                        text = { ComboText(option, Modifier.padding(vertical = 8.dp), highlighted = index == selectedIndex) },
                        onClick = {
                            expanded = false
                            onSelected(index)
                        },
                        enabled = option.enabled,
                        modifier = Modifier.testTag("${tag}_$index").semantics {
                            selected = index == selectedIndex
                            option.state?.let { stateDescription = it }
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun ComboText(option: ComboOption, modifier: Modifier = Modifier, highlighted: Boolean = false) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            option.title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = when {
                !option.enabled -> MaterialTheme.colorScheme.onSurfaceVariant
                highlighted -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.onSurface
            },
        )
        Text(option.detail, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/** Entrada al Reto diario en Inicio. */
@Composable
internal fun DailyChallengeCard(
    state: DailyUiState,
    inProgress: Boolean,
    nextWordInMillis: (LocalDate) -> Long?,
    onOpen: () -> Unit,
    onRetry: () -> Unit,
) {
    if (state is DailyUiState.Unavailable) return
    Surface(
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth().testTag("daily_challenge"),
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                stringResource(R.string.daily_challenge_title),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            when (state) {
                DailyUiState.Unavailable -> Unit
                DailyUiState.Loading -> Text(stringResource(R.string.daily_challenge_loading), style = MaterialTheme.typography.bodyMedium)
                DailyUiState.NeedsConnection -> {
                    Text(stringResource(R.string.daily_challenge_offline), style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = onRetry) { Text(stringResource(R.string.retry_load)) }
                }
                is DailyUiState.Ready -> {
                    val result = state.result
                    if (result == null) {
                        val mode = PracticeMode.forAnswerLanguage(state.challenge.answerLanguage)
                        Text(
                            stringResource(R.string.daily_challenge_description, stringResource(mode.subtitle)),
                            style = MaterialTheme.typography.bodyMedium,
                        )
                        Button(
                            onClick = onOpen,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                            shape = RoundedCornerShape(14.dp),
                        ) {
                            Text(
                                stringResource(if (inProgress) R.string.daily_challenge_continue else R.string.daily_challenge_play),
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    } else {
                        Text(
                            stringResource(if (result.won) R.string.daily_challenge_won else R.string.daily_challenge_done),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        NextWordCountdown(state.challenge.date, nextWordInMillis)
                        OutlinedButton(
                            onClick = onOpen,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                            shape = RoundedCornerShape(14.dp),
                        ) {
                            Text(stringResource(R.string.view_result), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
