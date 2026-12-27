# Pistas

Ayudan en la **práctica normal**. No están disponibles en el Reto diario, para que sea igual para todos, ni en Repaso, que no conserva las partidas a medias.

## Dónde se ven

- **Práctica:** debajo de **Comprobar**. Cada pista usada se convierte en su resultado y, al llegar al límite de la palabra, desaparecen los botones.
- **Inicio:** el foco con el número de pistas, arriba. Al tocarlo se explica cómo ganar más.

## Reglas

| Pista | Qué muestra | Costo |
| --- | --- | --- |
| Ver ejemplo | La frase de ejemplo con un hueco en lugar de la respuesta | 1 |
| Revelar letra | La primera letra que falte por descubrir, en su posición | 2 |

- Máximo **2 pistas por palabra** y **10 guardadas**. Lo que se gane por encima del máximo se pierde.
- No gastan intentos. Acertar con pistas cuenta para la racha y el nivel.
- No se puede revelar la última letra que falta.

| Cómo se ganan | Pistas |
| --- | --- |
| Al empezar | 3 |
| Terminar el Reto diario | 1, y 1 más si se acierta |
| Cada 7 días seguidos de racha | 3 |
| Desbloquear un nivel, en cada modo | 5 |

Quien ya tenía avance recibe las pistas que le corresponden por su historial, hasta 10.

## Cómo se calculan

No se guarda un saldo. `HintRules.balance` recorre el historial en orden, suma lo ganado y resta `hintsSpent`, las pistas gastadas en cada partida. Así el resultado es el mismo al reinstalar o cambiar de teléfono con la misma cuenta.

Las pistas de una palabra sin terminar se guardan en el teléfono junto con sus intentos: salir de la partida no las devuelve.

## Antes de publicar

1. **Publicar `firebase/firestore.rules`** en Firestore > Reglas. Con las reglas anteriores, una partida con pistas no se puede subir y la sincronización se detiene. Las versiones anteriores de la app siguen funcionando con las reglas nuevas.
2. Incluir en el commit `app/schemas/…/3.json`, que se genera al compilar.

La base de datos pasa a la **versión 3** (`MIGRATION_2_3`): añade la columna `hintsSpent` con valor 0 y conserva todo lo demás.

## Límites

- Si se borran los datos de la app con una palabra a medias, se recuperan las pistas gastadas en esa palabra, porque todavía no está en el historial.
- Sin cuenta, desinstalar borra el historial y se empieza otra vez con 3.
- El orden del historial usa la fecha del teléfono al terminar cada partida; cambiarla puede alterar el saldo.

## Código

- `domain/hints/HintRules.kt`: reglas y saldo, con pruebas en `HintRulesTest`.
- `ui/HintPanel.kt`: panel de la práctica y contador. Usa los iconos `ic_hint`, `ic_hint_example` e `ic_hint_letter`.
- `data/progress/PracticeSessionStore.kt`: pistas de las palabras a medias.
