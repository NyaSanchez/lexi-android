# Partida y resultado

Cómo se juega una palabra y qué se muestra al terminar. Las reglas de evaluación están en [Motor de partida](MOTOR_PARTIDA.md).

## Tablero

- Se ven la definición, el nivel, el número de letras y seis filas.
- La respuesta se escribe **en la fila activa**. Al tocar una casilla ocupada se sustituye esa letra; al tocar una vacía se sigue escribiendo al final.
- **Comprobar**, o la acción del teclado, envía el intento. Antes de enviarlo no hay pistas.
- Verde con ✓: posición correcta. Amarillo con ↔: la letra va en otra posición. Rojo con ×: sin coincidencia disponible.
- Un error de longitud o de caracteres muestra el motivo y no consume intento.
- Un texto pegado más largo que la palabra se rechaza completo; no se recorta.
- Las tildes y la ñ ocupan una casilla y son necesarias para acertar.
- En la práctica, debajo del tablero están las [pistas](PISTAS.md).

## Resultado

Al acertar o agotar los intentos, el tablero sigue visible y **Ver resultado** muestra:

- Si se acertó y en cuántos intentos.
- La solución y su traducción.
- La frase de ejemplo en el idioma de la respuesta y su traducción. También aparece al perder.
- **Ver mis intentos**, para desplegar el tablero.
- **Siguiente palabra**, cuando el resultado ya está guardado, y **Volver al inicio**.
- La opción de pasar al siguiente nivel, si se alcanzó la meta.

| Se responde en | Solución | Primer ejemplo | Traducción |
| --- | --- | --- | --- |
| Inglés | HOUSE · casa | This is my house. | Esta es mi casa. |
| Español | CASA · house | Esta es mi casa. | This is my house. |

La partida se guarda al terminar, aunque no se abra el resultado.

## Qué se conserva

- **Al girar el teléfono:** palabra, intentos, borrador, pistas y resultado.
- **Al salir de la práctica o cerrar la app:** palabra, intentos enviados y pistas, separados por cuenta, modo y nivel. El borrador sin enviar puede perderse.
- **En Repaso:** salir a medias pide confirmación y descarta los intentos.

Qué palabra se abre después se explica en [Cuenta y racha verificada](CUENTA_Y_RACHA.md#en-qué-palabra-continúa-la-práctica).

## Código

Rutas desde `app/src/main/java/io/github/nyasanchez/lexi/`:

- `ui/PracticeScreen.kt`: estado de la partida, envío y guardado. `PracticeContent` se comparte con Repaso y el Reto diario.
- `ui/GuessBoard.kt`, `ui/GuessRowEditor.kt`: tablero, símbolos y escritura en casillas.
- `ui/PracticeResultScreen.kt`: resultado y ejemplos.
- `data/progress/PracticeSessionStore.kt`: palabras a medias.

Pruebas de pantalla: `BoardInputTest` y `PracticeFlowTest`, en `app/src/androidTest/`.
