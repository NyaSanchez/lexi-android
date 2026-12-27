package io.github.nyasanchez.lexi.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import io.github.nyasanchez.lexi.R
import io.github.nyasanchez.lexi.domain.hints.HintType

/** Pistas de la palabra actual. `example` y `letters` solo tienen valor si ya se revelaron. */
internal data class HintUiState(
    val available: Int,
    val example: String?,
    val letters: Map<Int, Char>,
    val wordLength: Int,
    val limitReached: Boolean,
    val canShowExample: Boolean,
    val canRevealLetter: Boolean,
)

private val HintShape = RoundedCornerShape(14.dp)

/** Cada pista usada se convierte en su resultado; al llegar al límite de la palabra ya no quedan botones. */
@Composable
internal fun HintPanel(state: HintUiState, onUse: (HintType) -> Unit) {
    Column(Modifier.fillMaxWidth().testTag("hint_panel"), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                stringResource(R.string.hints_title),
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f),
            )
            HintCount(state.available)
        }
        state.example?.let { HintResult(R.drawable.ic_hint_example, it, it) }
        if (state.letters.isNotEmpty()) {
            val spoken = state.letters.toSortedMap()
                .map { (index, letter) -> stringResource(R.string.hint_letter, index + 1, letter.toString()) }
                .joinToString()
            val pattern = (0 until state.wordLength).joinToString(" ") { (state.letters[it] ?: '_').toString() }
            HintResult(R.drawable.ic_hint_letter, pattern, spoken)
        }
        if (!state.limitReached) {
            val example: @Composable (Modifier) -> Unit = { modifier ->
                HintOption(HintType.EXAMPLE, state.canShowExample, onUse, modifier)
            }
            val letter: @Composable (Modifier) -> Unit = { modifier ->
                HintOption(HintType.LETTER, state.canRevealLetter, onUse, modifier)
            }
            // Con letra grande los dos botones no caben en una fila.
            if (state.example != null) {
                letter(Modifier.fillMaxWidth())
            } else if (LocalDensity.current.fontScale > 1.2f) {
                example(Modifier.fillMaxWidth())
                letter(Modifier.fillMaxWidth())
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    example(Modifier.weight(1f))
                    letter(Modifier.weight(1f))
                }
            }
        }
    }
}

/** Foco con el número de pistas. Con `onClick` funciona como botón. */
@Composable
internal fun HintCount(count: Int, onClick: (() -> Unit)? = null) {
    val description = pluralStringResource(R.plurals.hints_available, count, count)
    val content: @Composable () -> Unit = {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                .clearAndSetSemantics { contentDescription = description },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            HintIcon(R.drawable.ic_hint, 20)
            Text(count.toString(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
        }
    }
    val color = MaterialTheme.colorScheme.primaryContainer
    val textColor = MaterialTheme.colorScheme.onPrimaryContainer
    if (onClick != null) {
        Surface(onClick = onClick, shape = HintShape, color = color, contentColor = textColor, content = content)
    } else {
        Surface(shape = HintShape, color = color, contentColor = textColor, content = content)
    }
}

@Composable
private fun HintOption(type: HintType, enabled: Boolean, onUse: (HintType) -> Unit, modifier: Modifier) {
    val label = stringResource(if (type == HintType.EXAMPLE) R.string.hint_example else R.string.hint_one_letter)
    val action = stringResource(if (type == HintType.EXAMPLE) R.string.hint_show_example else R.string.hint_reveal_letter)
    val description = pluralStringResource(R.plurals.hint_cost, type.cost, action, type.cost)
    Surface(
        onClick = { onUse(type) },
        enabled = enabled,
        shape = HintShape,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        modifier = modifier.alpha(if (enabled) 1f else 0.5f).testTag("hint_${type.name.lowercase()}"),
    ) {
        Row(
            modifier = Modifier.heightIn(min = 48.dp).padding(horizontal = 12.dp, vertical = 8.dp)
                .clearAndSetSemantics { contentDescription = description },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            HintIcon(if (type == HintType.EXAMPLE) R.drawable.ic_hint_example else R.drawable.ic_hint_letter, 22)
            Text(label, style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1f))
            Row(verticalAlignment = Alignment.CenterVertically) {
                HintIcon(R.drawable.ic_hint, 16)
                Text(type.cost.toString(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun HintResult(@DrawableRes icon: Int, text: String, spoken: String) {
    Surface(
        shape = HintShape,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.heightIn(min = 48.dp).padding(horizontal = 12.dp, vertical = 10.dp)
                .clearAndSetSemantics {
                    contentDescription = spoken
                    liveRegion = LiveRegionMode.Polite
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            HintIcon(icon, 22)
            Text(text, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
private fun HintIcon(@DrawableRes icon: Int, size: Int) {
    Icon(
        painterResource(icon),
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(size.dp),
    )
}
