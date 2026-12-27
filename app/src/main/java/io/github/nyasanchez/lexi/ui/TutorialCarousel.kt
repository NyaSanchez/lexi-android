package io.github.nyasanchez.lexi.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.nyasanchez.lexi.R

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TutorialCarousel(onDismiss: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { 8 })

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.95f)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(24.dp)
        ) {

            Text(
                text = "¡Bienvenido a Lexi!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(32.dp))

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) { page ->
                when (page) {
                    0 -> TutorialPage(
                        title = "Elige tu práctica",
                        description = "1. Selecciona tu modo de juego preferido.\n\n2. Haz clic en 'Empezar' para iniciar tu sesión.\n\nNOTA. El avance entre ambos modos es independiente",
                        iconRes = R.drawable.ic_book
                    )
                    1 -> TutorialPage(
                        title = "Niveles de Dificultad",
                        description = "1. Mientras más juegues, estarás desbloqueando niveles de dificultad.\n\n2. Los niveles se separan en: A1, A2, B1, B2, C1 y C2. ¡Completa todos!",
                        iconRes = R.drawable.ic_difficult
                    )
                    2 -> TutorialPage(
                        title = "Zona De Repaso",
                        description = "¿Te equivocaste en una palabra?\nNo te preocupes, accede a la zona de repaso donde aparecerán las palabras para seguir intentando.",
                        iconRes = R.drawable.ic_review
                    )
                    3 -> TutorialPage(
                        title = "Adivina la palabra",
                        description = "Escribe la palabra correcta. Los colores te indicarán si las letras están en la posición adecuada.",
                        iconRes = R.drawable.ic_progress
                    )
                    4 -> TutorialPage(
                        title = "Usa tus pistas",
                        description = "¿Te atoraste? Mira un ejemplo o revela una letra. Empiezas con 3 pistas y puedes usar hasta 2 por palabra.\n\nGana más con el Reto diario, tu racha y los niveles nuevos.",
                        iconRes = R.drawable.ic_hint
                    )
                    5 -> TutorialPage(
                        title = "Reto diario",
                        description = "Cada día hay una palabra nueva, igual para todos. Tienes seis intentos y solo puedes jugarla una vez.\n\nLa dificultad aumenta de lunes a domingo. Al terminar, ¡reta a un amigo!\n\nNOTA. Necesitas Internet para conocer la palabra del día.",
                        iconRes = R.drawable.ic_difficult
                    )
                    6 -> TutorialPage(
                        title = "Mantén tu racha",
                        description = "Completa tu práctica diaria para sumar días a tu racha de estudio. ¡No te rindas!",
                        iconRes = R.drawable.ic_flame
                    )
                    7 -> TutorialPage(
                        title = "Botón de Actualizaciones",
                        description = "En la parte superior derecha de la pantalla, aparecerá un símbolo que al seleccionar te mencionará todas las actualizaciones de la última versión.",
                        iconRes = R.drawable.ic_warning_update
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                repeat(pagerState.pageCount) { iteration ->
                    val color = if (pagerState.currentPage == iteration) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.outlineVariant
                    }
                    Box(
                        modifier = Modifier
                            .padding(4.dp)
                            .clip(CircleShape)
                            .background(color)
                            .size(10.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(56.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                val buttonText = if (pagerState.currentPage == pagerState.pageCount - 1) "¡Empezar a jugar!" else "Omitir tutorial"
                Text(text = buttonText, style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
fun TutorialPage(title: String, description: String, iconRes: Int) {
    val scrollState = rememberScrollState() // Estado del scroll

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .verticalScroll(scrollState) // <-- Scroll agregado aquí
                .padding(32.dp)
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}