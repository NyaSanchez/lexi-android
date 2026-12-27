# Guardado de progreso

Las partidas se guardan primero en el teléfono, con o sin Internet. Si hay una cuenta, después se copian a la nube; eso se explica en [Cuenta y racha verificada](CUENTA_Y_RACHA.md).

## Qué se guarda

La base de datos es `lexi-progress.db` (Room, versión 3). Cada partida terminada ocupa una fila en dos tablas, unidas por `sessionId`.

**`completed_games`: el resultado**

| Campo | Contenido |
| --- | --- |
| `sessionId` | Identificador de la partida. En el Reto diario empieza con `daily-` y la fecha |
| `entryId`, `answerLanguage` | Palabra y modo |
| `answer`, `translation` | Textos en el momento de jugar |
| `won`, `attempts` | Resultado e intentos |
| `completedAt`, `localDate`, `zoneId` | Momento en que terminó, según el teléfono |

**`game_records`: lo que no es el resultado**

| Campo | Contenido |
| --- | --- |
| `ownerId` | Cuenta, o vacío si se juega sin cuenta |
| `streakDay`, `dayStatus` | Día que cuenta para la racha y cómo se verificó |
| `elapsedMillis`, `bootCount` | Lectura del cronómetro para verificar el día después |
| `hintsSpent` | Pistas gastadas |
| `uploaded` | Si ya está en la nube |

Las partidas abandonadas y los borradores no se guardan aquí. Las palabras a medias están en `PracticeSessionStore`, fuera de la base de datos.

## Reglas

- Un `sessionId` se guarda una sola vez: girar la pantalla o reintentar no duplica la partida.
- **Siguiente palabra** se activa cuando el resultado ya se guardó. Si falla, aparece **Reintentar guardado**.
- Un error de lectura no se muestra como un historial vacío.

## Qué muestra Progreso

- **Partidas terminadas, aciertos y sin acierto**, de todo el historial.
- **Palabras distintas acertadas:** HOUSE y CASA cuentan como una.
- **Últimas partidas:** las 20 más recientes, incluidos Repaso y el Reto diario.

Niveles, Repaso, racha, posición en la práctica y pistas se calculan con estas mismas partidas; no se guarda un contador aparte.

## Cambiar la base de datos

| Versión | Cambio |
| --- | --- |
| 1 | `completed_games` |
| 2 | `game_records`: cuenta, día verificado y subida |
| 3 | `hintsSpent` |

Para la siguiente: aumentar la versión en `ProgressDatabase.kt`, añadir la migración, compilar para generar el esquema en `app/schemas/` y ampliar `ProgressDatabaseTest`. No se usa la recreación destructiva: borraría el progreso.

## Código

Rutas desde `app/src/main/java/io/github/nyasanchez/lexi/`:

- `data/progress/SavedGame.kt`, `data/progress/GameRecord.kt`: tablas.
- `data/progress/ProgressDao.kt`, `data/progress/ProgressDatabase.kt`: consultas, versión y migraciones.
- `data/progress/ProgressRepository.kt`: guardado y confirmación de días.
- `ui/ProgressViewModel.kt`, `ui/ProgressScreen.kt`: estados y pantalla.
