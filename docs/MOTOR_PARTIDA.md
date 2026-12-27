# Motor de partida

Reglas de una partida, independientes de la interfaz. Las usan la práctica, Repaso y el Reto diario.

## Reglas

1. Hay seis intentos y la solución no se muestra hasta terminar.
2. Se aceptan mayúsculas y minúsculas, y se quitan los espacios exteriores. El texto se normaliza a Unicode NFC.
3. En inglés se admiten A–Z. En español, además, Á, É, Í, Ó, Ú, Ü y Ñ.
4. Un envío vacío, con otros caracteres o de longitud incorrecta se rechaza sin consumir intento.
5. No se consulta un diccionario: cualquier combinación válida consume intento, también si se repite.
6. Las tildes y la ñ cuentan: ARBOL no acierta ÁRBOL.
7. Acertar termina la partida, incluso en el sexto intento. Seis errores son una derrota.
8. Una partida terminada rechaza más envíos.

## Letras repetidas

Primero se marcan las posiciones exactas. Después, de izquierda a derecha, las letras que quedan disponibles en la solución.

| Estado | Tablero | Significado |
| --- | --- | --- |
| `CORRECT` | Verde ✓ | Letra y posición correctas |
| `PRESENT` | Amarillo ↔ | Letra disponible en otra posición |
| `ABSENT` | Rojo × | Sin coincidencia disponible, incluidas las repetidas de más |

| Solución | Intento | Evaluación |
| --- | --- | --- |
| HOUSE | SHARE | amarillo, amarillo, rojo, rojo, verde |
| CASA | COSA | verde, rojo, verde, verde |
| APPLE | PAPAL | amarillo, amarillo, verde, rojo, amarillo |
| ARRAY | AAAAA | verde, rojo, rojo, verde, rojo |

## Código

En `app/src/main/java/io/github/nyasanchez/lexi/domain/game/`:

- `WordGame.kt`: partida, intentos y reconstrucción desde el historial.
- `GameState.kt`: estado, errores y resultado de un envío.
- `GuessInput.kt`: normalización y validación.
- `LetterEvaluator.kt`: pistas por letra.

```kotlin
val entry = requireNotNull(LocalVocabularyRepository().findById("house"))
val game = WordGame(entry.exerciseFor(VocabularyLanguage.ENGLISH))
game.submit("SHARE") // aceptado, quedan cinco intentos
game.submit("HOUSE") // aceptado, estado WON
```

`Accepted` indica que el intento se evaluó, no que se acertó: para eso se consulta `state.status`.

Pruebas: `LetterEvaluatorTest`, `WordGameTest` y `GameRestoreTest`.
