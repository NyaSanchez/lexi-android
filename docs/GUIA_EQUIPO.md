# Guía del equipo

Lo necesario para instalar el proyecto, hacer un cambio y publicarlo. Las funciones y versiones están en el [README](../README.md).

## 1. Instalar el proyecto

1. Instalar GitHub Desktop y Android Studio.
2. En GitHub Desktop: **File > Clone repository > URL** y pegar `https://github.com/NyaSanchez/lexi-android`. Conviene una carpeta que no sincronice OneDrive.
3. En Android Studio, abrir la carpeta que contiene `settings.gradle.kts` e instalar Android SDK Platform **36** si lo pide.
4. Esperar a que termine **Gradle Sync** y pulsar **Run**.

Se usa el Gradle Wrapper incluido. `local.properties` es de cada computadora y no se versiona.

### Inicio de sesión con Google

Sin `app/google-services.json` la app compila y funciona, pero no muestra la cuenta. Para activarla:

1. Pedir acceso al proyecto de Firebase.
2. Registrar la huella **SHA-1** de la computadora (`.\gradlew.bat :app:signingReport`, variante `debug`).
3. Descargar `google-services.json` y colocarlo en `app/`.

El repositorio es público: ese archivo está en `.gitignore` y no se debe subir. Tampoco claves de firma, contraseñas ni correos de testers.

## 2. Hacer un cambio

1. En GitHub Desktop, seleccionar `main` y pulsar **Pull origin**.
2. Crear una rama: `feat/…`, `fix/…`, `docs/…` o `release/…`.
3. Hacer el cambio, probarlo y revisar **Changes** antes del commit.
4. Publicar la rama y abrir un pull request hacia `main`, con qué cambió y qué se probó.
5. Integrar con **Squash and merge** y actualizar `main` antes de empezar otra tarea.

Las correcciones de documentación pueden ir directamente a `main`.

- Los commits, issues y pull requests se escriben en **inglés**; el código comenta en **español** y los textos de la app están en `res/values/strings.xml`.
- Marcar como probado solo lo que se probó. Los casos manuales están en la [matriz de pruebas](pruebas.md).
- Si cambia el comportamiento, actualizar el documento de esa función en el mismo pull request.

## 3. Lo que no se debe romper

- **Los ID de las palabras no cambian.** El progreso guardado depende de ellos.
- **El orden y la fecha de inicio del Reto diario no cambian** después de publicar. Véase [Reto diario](RETO_DIARIO.md).
- **La base de datos se migra, nunca se borra.** Al cambiar una tabla: subir la versión, añadir la migración e incluir el esquema nuevo de `app/schemas/`.
- **Las reglas de Firestore se publican antes que la app** que las necesita, y deben seguir aceptando las versiones anteriores.
- **La racha no usa la fecha del teléfono**, sino la hora del servidor.
- **Hay personas usando Lexi:** una actualización debe conservar su historial, niveles y racha.

## 4. Publicar en Google Play

1. Subir `versionCode` y `versionName` en `app/build.gradle.kts`, y actualizar las novedades (`UpdateNoticeDialog` en `HomeScreen.kt`), la tabla de versiones del README y el tutorial si hace falta.
2. Si cambiaron los datos que se guardan, actualizar `docs/privacidad.html` y **Seguridad de los datos** en Play Console.
3. Si cambió `firebase/firestore.rules`, publicarlo en Firebase.
4. Ejecutar las pruebas unitarias desde `main` actualizado.
5. En Android Studio: **Build > Generate Signed App Bundle**, con `google-services.json` en su lugar, la clave de subida de siempre y la variante `release`. El resultado queda en `app/release/`.
6. Subirlo a la **prueba cerrada** y enviarlo a revisión.
7. Actualizar desde Play, **sin desinstalar**, un teléfono con la versión anterior. Comprobar historial, niveles, racha e inicio de sesión.
8. Promover esa misma versión a **producción**, de preferencia por etapas.

En Firebase deben estar registradas las SHA-1 de **todos** los certificados de firma de la app que muestre Play Console (clásicos y poscuántico), además de la de cada computadora. Sin ellas, el inicio de sesión falla en las versiones instaladas desde Google Play.

Un paquete publicado no se puede retirar de los teléfonos: un error se corrige con otra versión.

## 5. Problemas frecuentes

| Síntoma | Qué revisar |
| --- | --- |
| No aparece la tarjeta de cuenta | Falta `app/google-services.json` |
| El inicio de sesión falla | La SHA-1 de esa computadora o de Play no está en Firebase |
| Error al leer `google-services.json` | El archivo se modificó por accidente; descargarlo otra vez |
| El progreso no se sube | Reglas de Firestore sin publicar, o sin Internet |
| La app se cierra al instalar una versión anterior | La base de datos ya se actualizó; desinstalar primero (se pierde el progreso sin cuenta) |
| Android no permite actualizar desde Android Studio | La app instalada viene de Google Play y tiene otra firma; desinstalarla |
| SDK o JDK no encontrado | Configurarlos en Android Studio; no copiar `local.properties` |

Al reportar un error: versión o commit, teléfono y Android, pasos, resultado esperado y resultado obtenido.
