# Reto diario

Una palabra por día, igual para todas las personas, con seis intentos.

## Reglas

- El banco tiene **371 palabras** (53 semanas) que no se repiten con las 300 de los niveles.
- La dificultad crece durante la semana: lunes A1, martes A2, miércoles y jueves B1, viernes B2, sábado C1 y domingo C2.
- El idioma alterna cada día: uno se responde en inglés y el siguiente en español. Al terminar las 371, el banco se repite con el idioma contrario.
- El día es el de la Ciudad de México según el servidor. Sin hora verificada, Inicio pide conectarse a Internet.
- Se juega una vez por día. Salir a medias conserva los intentos en ese teléfono.
- Si se abre antes de medianoche y se termina después, se resuelve la palabra que se abrió; la racha cuenta el día del acierto.
- Cuenta para la racha y el historial, no para los niveles. Una palabra perdida no pasa a Repaso. Un día sin jugar no se recupera.
- No se pueden usar [pistas](PISTAS.md), para que sea igual para todos. Terminarlo da 1 pista, y 1 más si se acierta.
- **Retar a un amigo** comparte el resultado y la pista del día (definición, número de letras e idioma), nunca la palabra.

Con cuenta de Google, el resultado se sincroniza y el reto no se repite en otro teléfono. Ahí se muestran la solución y el número de intentos, sin el tablero, porque las letras escritas no se suben.

## Qué palabra toca

`DailyChallenges.forDate(fecha)` cuenta los días desde `START`: el número de día elige la palabra (`resto entre 371`) y si es par o impar decide el idioma.

La partida se guarda con el identificador `daily-AAAA-MM-DD-<uuid>`. Así se sabe si ese día ya se jugó sin cambiar la base de datos ni las reglas de Firebase.

## Qué no se puede cambiar

El reto empezó el **lunes 21 de diciembre de 2026** (`START`) y se incluye desde la versión 0.3.0.

**No se debe cambiar `START` ni el orden de las palabras**: dos versiones de la app mostrarían retos distintos el mismo día. Sí se pueden corregir definiciones y ejemplos. Para ampliar el banco, añadir semanas completas al final antes de que termine la vuelta y conservar un total impar.

## Límites

- El banco está dentro de la app: quien revise el código puede ver las palabras futuras.
- Quien juega sin cuenta puede repetir el reto si borra los datos de la app.
- Si se juega en dos teléfonos con la misma cuenta antes de sincronizar, se guardan ambas partidas y cuenta como reto la primera.

## Código

- `data/vocabulary/DailyVocabulary.kt`: banco ordenado.
- `domain/daily/DailyChallenge.kt`: palabra del día y texto para compartir, con pruebas en `DailyChallengesTest`.
- `ui/DailyChallengeScreen.kt`: partida y resultado.
- `ui/HomeControls.kt`: tarjeta del reto y listas desplegables de Inicio.
