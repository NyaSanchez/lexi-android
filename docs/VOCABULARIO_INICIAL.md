# Vocabulario

Las palabras están dentro de la app y no necesitan Internet. Las definiciones y los ejemplos se redactaron para Lexi; no proceden de un diccionario externo.

| Banco | Palabras | Archivo |
| --- | --- | --- |
| Básico (A1 y A2) | 100 | `BasicVocabulary.kt` |
| Intermedio (B1 y B2) | 100 | `IntermediateVocabulary.kt` |
| Avanzado (C1 y C2) | 100 | `AdvancedVocabulary.kt` |
| [Reto diario](RETO_DIARIO.md) | 371 | `DailyVocabulary.kt` |

Están en `app/src/main/java/io/github/nyasanchez/lexi/data/vocabulary/`. Ninguna palabra del reto se repite en los niveles.

Cada entrada tiene un ID y, en los dos idiomas, una palabra, una definición y un ejemplo. Al responder en inglés se muestra la definición en español, y al revés. `CefrAssignment.kt` reparte cada nivel en dos subniveles.

## Reglas para añadir o corregir

1. **No cambiar el ID** de una palabra publicada: enlaza el progreso de las personas. Los textos sí se pueden corregir.
2. Una sola palabra por idioma, en minúsculas, sin espacios ni guiones, con sus tildes y ñ.
3. La definición no debe contener la palabra.
4. El ejemplo debe incluir la palabra **exactamente igual**: la pista *Ver ejemplo* la sustituye por un hueco. Los dos ejemplos deben expresar la misma idea.
5. Preferir palabras de 10 letras o menos para que quepan en el tablero.
6. Si cambia el número de palabras de un nivel, actualizar `CefrAssignment.kt`, las pruebas y [Niveles](NIVELES.md).
7. En el Reto diario **no se puede cambiar el orden** ni insertar palabras en medio.

Las pruebas detectan ID repetidos, textos vacíos, ejemplos sin la palabra y palabras duplicadas. No revisan el significado: una persona debe leer los textos.

## Pendiente

- Revisión del equipo de los textos del Reto diario.
- Validar el reparto en subniveles con el English Vocabulary Profile.
