# Lexi

Aplicación nativa de Android para practicar vocabulario en español e inglés: lee una definición, escribe la palabra en el otro idioma y usa las pistas de colores para acertar en seis intentos.

[Descargar en Google Play](https://play.google.com/store/apps/details?id=io.github.nyasanchez.lexi)

Lexi empezó como un proyecto escolar y hoy la mantiene su equipo por gusto.

## Qué incluye

- **Dos modos:** definición en español y respuesta en inglés, o al revés. Cada modo lleva su propio avance y orden de palabras.
- **Tres niveles** de 100 palabras (A1 a C2). El siguiente se abre al acertar el 70 % del anterior.
- **Reto diario:** una palabra por día, igual para todas las personas.
- **Pistas** que se ganan jugando y se usan en la práctica.
- **Repaso** de las palabras que no se acertaron.
- **Racha** verificada con la hora del servidor.
- **Cuenta de Google opcional** para guardar el progreso y recuperarlo en otro teléfono. Sin cuenta se puede jugar igual.
- Tema claro y oscuro.

## Versiones

| versionName | versionCode | Fecha | Canal | Cambios |
| --- | --- | --- | --- | --- |
| 0.1.0 | 1 | 02/11/2026 | Prueba cerrada | Primera publicación. |
| 0.2.0 | 2 | 07/11/2026 | Prueba cerrada | Niveles, tutorial y corrección del selector de texto. |
| 0.2.1 | 3 | 23/11/2026 | Producción | Repaso de las palabras no acertadas. |
| 0.3.0 | 4 | En revisión | Prueba cerrada | Cuenta de Google, racha verificada, Reto diario, pistas y orden distinto por modo. |

## Ejecutar el proyecto

1. En Android Studio, abrir la carpeta que contiene `settings.gradle.kts` y esperar a que termine la sincronización de Gradle.
2. Elegir un emulador o teléfono con Android 8.0 (API 26) o superior y pulsar **Run**.

La app compila sin más configuración. Para usar el inicio de sesión hace falta un `app/google-services.json` propio, que no se versiona; véase [Configurar Firebase](docs/CUENTA_Y_RACHA.md#configurar-firebase).

Compilación, pruebas unitarias y lint desde la terminal:

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

Las pruebas de pantalla y de base de datos necesitan un emulador o un teléfono desbloqueado:

```powershell
.\gradlew.bat :app:connectedDebugAndroidTest
```

## Tecnología

| Elemento | Versión |
| --- | --- |
| Kotlin y compilador de Compose | 2.4.20 |
| Android Gradle Plugin / Gradle | 9.3.3 / 9.5.1 |
| Compose BOM | 2026.06.01 |
| Navigation Compose | 2.9.8 |
| Room / KSP | 2.8.5 / 2.3.10 |
| Lifecycle | 2.10.0 |
| Firebase BoM (Authentication y Firestore) | 34.14.1 |
| Android mínimo / compileSdk / targetSdk | 26 / 36 / 36 |

Las versiones se centralizan en `gradle/libs.versions.toml`.

## Estructura

Rutas desde `app/src/main/java/io/github/nyasanchez/lexi/`:

| Carpeta | Contenido |
| --- | --- |
| `data/vocabulary/` | Palabras de los niveles y del Reto diario |
| `data/progress/` | Partidas guardadas con Room y palabras a medias |
| `data/account/`, `data/time/` | Cuenta, sincronización y hora del servidor |
| `domain/` | Reglas de partida, niveles, racha, Repaso, orden, Reto diario y pistas; no dependen de la interfaz |
| `ui/` | Pantallas y navegación con Jetpack Compose |

Además, `firebase/firestore.rules` contiene las reglas de la nube y `app/schemas/` los esquemas de la base de datos.

## Documentación

**Para empezar**
- [Guía del equipo](docs/GUIA_EQUIPO.md): instalación, forma de trabajo y publicación en Google Play.
- [Reglas del juego](docs/REQUISITOS.md): comportamiento acordado y pendientes.

**Funciones**
- [Inicio y navegación](docs/INICIO_NAVEGACION.md)
- [Partida y resultado](docs/PARTIDA.md)
- [Motor de partida](docs/MOTOR_PARTIDA.md)
- [Vocabulario](docs/VOCABULARIO_INICIAL.md)
- [Niveles](docs/NIVELES.md)
- [Repaso](docs/REPASO.md)
- [Reto diario](docs/RETO_DIARIO.md)
- [Pistas](docs/PISTAS.md)

**Datos y calidad**
- [Guardado de progreso](docs/GUARDADO_PROGRESO.md)
- [Cuenta y racha verificada](docs/CUENTA_Y_RACHA.md)
- [Matriz de pruebas](docs/pruebas.md)
- [Auditoría de vocabulario y accesibilidad](docs/auditoria-vocabulario-accesibilidad.md), de noviembre de 2026

**Archivo:** el [expediente de la Entrega 2](docs/entrega-2.md) y sus [evidencias](docs/evidencia/entrega-2/README.md) se conservan como registro de la etapa escolar y no se actualizan.

## Equipo

- Angel Isai Orozco Aguilar
- Angel Ricardo Téllez Girón Castro
- Zyanya Maxi Sánchez Valadez

Los errores y las propuestas se registran en [Issues](https://github.com/NyaSanchez/lexi-android/issues), en inglés. Se han usado asistentes de IA como apoyo en el código y la documentación.
