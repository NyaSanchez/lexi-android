# Reglas del juego

Comportamiento acordado de Lexi. Parte del diseño original, «Idea de App.pdf», y de las decisiones que el equipo tomó después. Cada función tiene su propio documento con el detalle.

## Objetivo

Practicar vocabulario y escritura con una meta sencilla: acertar al menos una palabra al día.

## Reglas principales

| Tema | Regla | Detalle |
| --- | --- | --- |
| Modos | Definición en español → respuesta en inglés, y al revés | [Inicio](INICIO_NAVEGACION.md) |
| Partida | Seis intentos; solo cuentan los válidos | [Motor](MOTOR_PARTIDA.md) |
| Tildes y ñ | Son necesarias para acertar | [Motor](MOTOR_PARTIDA.md) |
| Resultado | Solución, traducción y ejemplos, también al perder | [Partida](PARTIDA.md) |
| Niveles | Se abren al acertar el 70 % del anterior, en cada modo por separado | [Niveles](NIVELES.md) |
| Orden | Fijo, distinto en cada modo y de menor a mayor dificultad | [Niveles](NIVELES.md) |
| Repaso | Palabras perdidas y todavía no acertadas en ese modo | [Repaso](REPASO.md) |
| Racha | Días seguidos con al menos un acierto, hora de la Ciudad de México | [Racha](CUENTA_Y_RACHA.md) |
| Reto diario | Una palabra por día, igual para todas las personas y sin pistas | [Reto diario](RETO_DIARIO.md) |
| Pistas | Se ganan jugando y se usan en la práctica | [Pistas](PISTAS.md) |
| Cuenta | Opcional; sin ella se juega igual | [Cuenta](CUENTA_Y_RACHA.md) |

## Diseño

- Color principal violeta, fondos claros, tema oscuro y tarjetas redondeadas.
- Los colores del tablero siempre van con un símbolo.
- Controles de al menos 48 dp, textos que se adapten a letra grande y descripciones para lectores de pantalla.

## Pendiente

- Corregir los hallazgos de la [auditoría de accesibilidad](auditoria-vocabulario-accesibilidad.md), en especial el uso del tablero y el tutorial con TalkBack.
- Pronunciación con audio.
- Pantalla de ajustes.
- Calendario de días completados en Progreso.
