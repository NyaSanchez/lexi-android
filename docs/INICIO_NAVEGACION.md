# Inicio y navegación

## Inicio

De arriba abajo:

1. **Lexi**, el número de [pistas](PISTAS.md) y el icono de novedades.
2. **Práctica diaria:** racha, aviso si está en riesgo y si falta confirmar el día con Internet.
3. **[Reto diario](RETO_DIARIO.md):** jugar, continuar o ver el resultado.
4. **Modo y nivel**, en listas desplegables. Los niveles bloqueados indican cuánto falta para abrirlos. Debajo se ve el avance del nivel elegido.
5. **Empezar** y **Ver tutorial**.

El modo y el nivel elegidos se conservan al navegar y al girar el teléfono; al cerrar la app por completo vuelven a los iniciales.

## Pestañas

| Pestaña | Contenido |
| --- | --- |
| Inicio | Lo anterior |
| Repaso | Palabras que no se acertaron; véase [Repaso](REPASO.md) |
| Progreso | Cuenta de Google, totales, racha y últimas 20 partidas |
| Equipo | Personas que hacen Lexi |

Desde cualquier pestaña, Atrás regresa a Inicio. La práctica, el Repaso de una palabra y el Reto diario se abren sin la barra inferior.

## Tutorial y novedades

- El tutorial (`TutorialCarousel.kt`) aparece solo cuando la racha es 0 y una vez por sesión. **Ver tutorial** lo abre en cualquier momento.
- Las novedades (`UpdateNoticeDialog`, en `HomeScreen.kt`) se abren con su icono. Hay que actualizarlas en cada versión.

## Código

Rutas desde `app/src/main/java/io/github/nyasanchez/lexi/ui/`:

- `LexiApp.kt`: rutas, barra inferior y conexión con `ProgressViewModel`.
- `HomeScreen.kt`, `HomeControls.kt`: Inicio, listas desplegables y tarjeta del reto.
- `PracticeMode.kt`: relación entre cada modo y su idioma de respuesta.
