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
                        title = "Adivina la palabra",
                        description = "Lee la definición y escribe la palabra en el otro idioma.\n\nTienes seis intentos y los colores te dicen qué letras van bien.",
                        iconRes = R.drawable.ic_progress
                    )
                    1 -> TutorialPage(
                        title = "Elige tu práctica",
                        description = "Escoge el modo y el nivel en las listas de Inicio y toca 'Empezar'.\n\nCada modo lleva su propio avance.",
                        iconRes = R.drawable.ic_book
                    )
                    2 -> TutorialPage(
                        title = "Usa tus pistas",
                        description = "¿Te atoraste? Mira un ejemplo o revela una letra. Empiezas con 3 pistas y puedes usar hasta 2 por palabra.\n\nGana más con el Reto diario, tu racha y los niveles nuevos.",
                        iconRes = R.drawable.ic_hint
                    )
                    3 -> TutorialPage(
                        title = "Sube de nivel",
                        description = "Acierta el 70 % de las palabras de un nivel para abrir el siguiente.\n\nHay tres: Básico, Intermedio y Avanzado.",
                        iconRes = R.drawable.ic_difficult
                    )
                    4 -> TutorialPage(
                        title = "Repasa tus errores",
                        description = "Las palabras que no aciertes se guardan en Repaso para que lo intentes otra vez.",
                        iconRes = R.drawable.ic_review
                    )
                    5 -> TutorialPage(
                        title = "Reto diario",
                        description = "Cada día hay una palabra nueva, igual para todos. Tienes seis intentos y solo puedes jugarla una vez.\n\nLa dificultad aumenta de lunes a domingo. Al terminar, ¡reta a un amigo!\n\nNOTA. Necesitas Internet para conocer la palabra del día.",
                        iconRes = R.drawable.ic_difficult
                    )
                    6 -> TutorialPage(
                        title = "Mantén tu racha",
                        description = "Acierta al menos una palabra al día.\n\nCada 7 días seguidos ganas 3 pistas.",
                        iconRes = R.drawable.ic_flame
                    )
                    7 -> TutorialPage(
                        title = "Guarda tu progreso",
                        description = "Inicia sesión con Google en Progreso para no perder tu avance si cambias de teléfono.",
                        iconRes = R.drawable.ic_person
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