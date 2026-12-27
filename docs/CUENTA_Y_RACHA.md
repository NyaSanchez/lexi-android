# Cuenta y racha verificada

## Cómo se comporta

- **Sin cuenta** se juega igual que antes. El progreso se queda en el teléfono y la racha también usa la hora del servidor.
- **Con cuenta de Google**, el progreso del teléfono pasa a la cuenta, se guarda en la nube y se recupera en otros teléfonos.
- **Al cerrar sesión**, el progreso sigue visible y se puede continuar. Lo que se juegue se guarda para esa cuenta y se sube cuando vuelva a entrar.
- **Si entra otra cuenta** en el mismo teléfono, ve solo su progreso. Lo jugado antes del primer inicio de sesión pasa a la primera cuenta que entre.
- **Sin Internet** las partidas se guardan en el teléfono y se sincronizan al volver la conexión.
- **Las rachas anteriores** a esta versión se conservan con la fecha que ya tenían (`LEGACY`).
- **El día cambia** a medianoche de la Ciudad de México para todas las personas.

## En qué palabra continúa la práctica

La posición no se guarda en la nube: se calcula con las partidas de la cuenta (`PracticeOrder`), por separado en cada modo y nivel.

1. Si hay una palabra a medias en este teléfono, se retoma con sus intentos.
2. Si no, se abre la primera palabra sin jugar. **Siguiente palabra** también omite las ya jugadas; las perdidas quedan en Repaso.
3. Cuando ya se jugaron todas, se ofrecen las que faltan por acertar. Con el nivel completo se repiten en el orden de ese modo.

El avance se guarda por palabra, no por posición. Por eso cambiar el orden no borra ni repite nada: solo cambia cuál de las palabras pendientes sigue.

Los intentos de una palabra sin terminar se quedan en el teléfono, separados por cuenta, y no pasan a otro dispositivo.

## Cómo se verifica el día

1. Al abrir la app o recuperar la conexión, `ServerClock` pide la hora a un servidor de Google por HTTPS.
2. Esa hora avanza con el cronómetro interno del teléfono (`elapsedRealtime`), que no cambia al modificar la fecha.
3. Un acierto sin conexión guarda la lectura del cronómetro. Al reconectarse se calcula cuándo se jugó realmente, aunque hayan pasado varios días, y se confirma ese día.

Si el teléfono **se reinicia** después de jugar sin conexión y antes de conectarse, el cronómetro vuelve a cero y ya no se puede saber el día. Si no había una hora del servidor recibida antes de jugar, en ese mismo encendido, la partida cuenta para niveles y totales, pero no para la racha.

| `dayStatus` | Significado |
| --- | --- |
| `LEGACY` | Partida anterior a la verificación; conserva su fecha |
| `VERIFIED` | Día confirmado con la hora del servidor |
| `PENDING` | Acierto sin conexión, por confirmar |
| `NONE` | Derrota, o acierto cuyo día no se puede saber |

**Límite:** cambiar la fecha del teléfono ya no altera la racha. Una app modificada sí podría fingir aciertos; evitarlo requiere validar cada partida en un servidor (Cloud Functions, plan Blaze).

## Configurar Firebase

Sin `app/google-services.json` la app compila y funciona, pero no muestra el inicio de sesión.

1. En [Firebase](https://console.firebase.google.com), crear el proyecto `Lexi`. No hace falta Google Analytics.
2. Añadir una app de Android con el paquete `io.github.nyasanchez.lexi`.
3. Registrar la huella **SHA-1** de cada computadora que compile (`.\gradlew.bat :app:signingReport`, variante `debug`) y la de **Play Console > Firma de aplicaciones**, necesaria para la versión instalada desde Google Play.
4. En **Authentication > Sign-in method**, activar **Google**.
5. En **Firestore Database**, crear la base en **modo de producción**.
6. En **Firestore > Reglas**, pegar el contenido de `firebase/firestore.rules` y publicar.
7. Descargar `google-services.json` **después** de los pasos 3 y 4, y colocarlo en `app/`.

## Antes de publicar en Google Play

- Poner el correo de contacto en `docs/eliminar-cuenta.html` y publicar la página.
- Actualizar en Play Console la seguridad de los datos, la política de privacidad y el enlace para eliminar cuentas.
- Subir `versionCode`.

## Comprobación manual

1. Actualizar desde la versión anterior: historial, niveles y racha deben seguir igual.
2. Con Internet, acertar una palabra y cambiar la fecha del teléfono a mañana. Al acertar otra, la racha no debe aumentar.
3. En modo avión, reiniciar el teléfono y acertar: aparece el aviso de día por confirmar. Al conectarse, el día se confirma.
4. Iniciar sesión, desinstalar, reinstalar e iniciar sesión otra vez: el progreso debe volver.
5. Jugar seis palabras seguidas, cerrar sesión, volver a entrar y pulsar **Empezar**: debe abrirse la palabra 7.
6. Cerrar sesión: palabras, niveles, racha e historial no deben cambiar. Jugar una palabra, volver a entrar y comprobar que se sube a esa cuenta.
7. Entrar con otra cuenta: debe verse solo su progreso. Al volver a la primera, debe reaparecer el suyo.
8. Eliminar la cuenta: en Firestore no deben quedar documentos en `users/{cuenta}/games`.

## Código

- `domain/time/TrustedTime.kt`, `domain/streak/StreakRules.kt`: cálculo del día y de la racha, con pruebas unitarias.
- `domain/practice/PracticeOrder.kt`: palabra en la que continúa la práctica, con pruebas unitarias.
- `data/time/ServerClock.kt`: hora del servidor.
- `data/account/`: sesión, copia en la nube y coordinación.
- `data/progress/GameRecord.kt`: dueño, día verificado, [pistas](PISTAS.md) gastadas y estado de subida de cada partida (base de datos versión 3).
- `ui/AccountCard.kt`: tarjeta de cuenta en Progreso.
