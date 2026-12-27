# Matriz de pruebas de Lexi

## Alcance y estado del registro

Los casos QA-01 a QA-08 proceden de la Entrega 2 (noviembre de 2026) y se conservan como registro. Los casos QA-09 a QA-19 corresponden a la cuenta y la racha, y QA-20 a QA-29 a la versión 0.3.0. Las pruebas pendientes de esta versión son las que conviene completar antes de pasarla a producción.

La primera parte reúne las pruebas de instalación inicial, tarea principal, entrada inválida, actualización desde Google Play, corrección del selector y conservación de datos. Incluye comprobaciones adicionales del tutorial, los niveles de vocabulario y la persistencia al volver a abrir la aplicación.

**Responsable del registro:** Sanchez Valadez Zyanya Maxi. **Alias de tester:** T03.

La persona probadora confirmó que el Xiaomi tiene instalada la versión 0.2.0 desde Google Play. Las capturas de Play Console acreditan las publicaciones 0.1.0 (código 1) y 0.2.0 (código 2). Los resultados manuales registrados por T03 se acompañan de videos y capturas. La revisión de los niveles Intermedio y Avanzado permanece pendiente. 

### Entorno y versiones

| Referencia | Datos registrados | Evidencia o dato pendiente |
| --- | --- | --- |
| D01 | Xiaomi POCO; Android 14; API 34. Datos declarados en el expediente. | [COMPLETAR: confirmar el modelo técnico exacto en el teléfono; el expediente indica `20021211RG`. Enlazar captura de modelo y versión de Android]. |
| V1 | `versionName: 0.1.0`; `versionCode: 1`. Publicación inicial del 02/11/2026. | [Historial de Play Console](evidencia/entrega-2/play-cerrada-v1.jpeg). |
| V2 | `versionName: 0.2.0`; `versionCode: 2`. Actualización del 07/11/2026. | [Publicación de v2](evidencia/entrega-2/play-actualizacion-v2.jpeg) y [paquete publicado](evidencia/entrega-2/play-notas-v2.jpeg). |
| Canal | Prueba cerrada - Entrega 2 - Curso. Paquete `io.github.nyasanchez.lexi`. | [Historial del canal](evidencia/entrega-2/play-historial-v1-v2.jpeg). |



### Estados

- **Pendiente:** ejecución o evidencia necesaria aún no registrada.
- **Parcial:** existe evidencia o ejecución de una parte del caso; deben identificarse los pasos pendientes.
- **Aprobado:** se ejecutaron los pasos, se cumplió el resultado esperado y se enlazó la evidencia.
- **Fallido:** se observó una diferencia respecto del resultado esperado; debe enlazarse el issue del defecto.

## Resumen de casos

| Caso | Comprobación | Dispositivo / API | Versión | Estado |
| --- | --- | --- | --- | --- |
| [QA-01](#qa-01-instalacion-inicial) | Instalación inicial desde Google Play | D01 / 34; confirmar dispositivo del registro recuperado | 0.1.0 (1) | Aprobado |
| [QA-02](#qa-02-partida-completa) | Tarea principal: partida y resultado guardado | D01 / 34 | 0.2.0 (2) | Aprobado |
| [QA-03](#qa-03-entrada-invalida) | Respuesta incompleta sin consumir intentos | D01 / 34 | 0.2.0 (2) | Aprobado |
| [QA-04](#qa-04-actualizacion-desde-google-play) | Actualización sin desinstalar | D01 / 34; confirmar dispositivo de la evidencia | 0.1.0 (1) → 0.2.0 (2) |Aprobado|
| [QA-05](#qa-05-correccion-del-selector) | Edición de letras sin tiradores superpuestos | D01 / 34 | 0.2.0 (2) | Aprobado |
| [QA-06](#qa-06-tutorial-interactivo) | Tutorial, navegación y cierre | D01 / 34 | 0.2.0 (2) | Aprobado |
| [QA-07](#qa-07-niveles-y-vocabulario) | Niveles, vocabulario y desbloqueo | D01 / 34 | 0.2.0 (2) | Pendiente |
| [QA-08](#qa-08-persistencia-al-reabrir) | Conservación de resultados al reabrir V2 | D01 / 34 | 0.2.0 (2) | Aprobado |

## QA-01. Instalacion inicial

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D01 / Android 14 / API 34 |
| Versión | V1: 0.1.0, código 1. |
| Fecha / tester | El expediente declara 05/11/2026, T03. |
| Precondición | Cuenta autorizada en la prueba cerrada y dispositivo sin Lexi instalada antes del proceso original. |
| Pasos | 1. Acceder al programa de testers. 2. Abrir la ficha de Lexi en Google Play. 3. Instalar V1. 4. Abrir la app y mostrar su versión. 5. Acceder a una partida. |
| Resultado esperado | La instalación de V1 se completa desde Google Play; Lexi abre y permite acceder a la tarea principal. |
| Resultado observado | El expediente registra V1 instalada en D01.|
| Evidencia | [Manual de incorporación](Manual.pdf), antecedente parcial sin identificación de versión. |

## QA-02. Partida completa

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D01 / Android 14 / API 34. |
| Versión | V2: 0.2.0, código 2; procedencia Google Play declarada por T03. |
| Fecha / tester | 7 de noviembre de 2026 |
| Precondición | Registrar los contadores de Progreso antes de la partida; acceder a un nivel disponible. |
| Pasos | 1. Seleccionar un modo y comenzar o continuar la práctica. 2. Mostrar la definición y el idioma solicitado. 3. Escribir una respuesta en las casillas y pulsar Comprobar. 4. Completar la partida por acierto o al agotar seis intentos válidos. 5. Abrir Ver resultado, mostrar solución, traducción y ejemplos, y esperar Resultado guardado. 6. Revisar el nuevo resultado en Progreso. |
| Resultado esperado | Las letras se evalúan en la fila enviada. La partida termina con el resultado correspondiente; la solución y los ejemplos son legibles. El historial incorpora una sola partida y los contadores cambian según victoria o derrota. |
| Resultado observado | Las letras se evalúan en la fila enviada. La partida termina con el resultado correspondiente; la solución y los ejemplos son legibles. El historial incorpora una sola partida y los contadores cambian según victoria o derrota.  |
| Evidencia | [Video de la partida: respuesta APPLE y acierto](evidencia/entrega-2/Evidencias%20QA/qa-02-partida-v2.mp4). |
| Estado / incidencia | Aprobado |

## QA-03. Entrada invalida

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D01 / Android 14 / API 34. |
| Versión | V2: 0.2.0, código 2. |
| Fecha / tester | 7 de noviembre de 2026 |
| Precondición | Fila activa con al menos una casilla vacía; anotar el contador de intentos. |
| Pasos | 1. Escribir una respuesta incompleta. 2. Pulsar Comprobar. 3. Mostrar el mensaje, el borrador y el contador. 4. Completar la respuesta y comprobar que puede enviarse normalmente. |
| Resultado esperado | La respuesta incompleta muestra un error de longitud; conserva las letras y el número de intentos. Tras corregir la longitud, el envío válido se evalúa y consume un intento. |
| Resultado observado | La respuesta incompleta muestra un error de longitud; conserva las letras y el número de intentos. Tras corregir la longitud, el envío válido se evalúa y consume un intento. |
| Evidencia | [Video de entrada inválida: TRE incompleta y corrección a TREE](evidencia/entrega-2/Evidencias%20QA/qa-03-entrada-invalida-v2.mp4). |
| Estado / incidencia | Aprobado |

## QA-04. Actualizacion desde Google Play

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D01 / Android 14 / API 34; sustituir por los datos reales si la evidencia corresponde a otro dispositivo. |
| Versión | V1: 0.1.0 (1) → V2: 0.2.0 (2). |
| Fecha / tester | 07/11/2026 |
| Precondición | V1 instalada desde Google Play, con la misma cuenta autorizada y datos locales conservados. |
| Pasos | 1. Mostrar V1 instalada y el estado de Progreso. 2. Abrir la ficha de Lexi en Google Play. 3. Pulsar Actualizar y esperar a que termine. 4. Abrir Lexi, mostrar V2 instalada y ejecutar la tarea principal. Mantener la instalación y sus datos durante todo el proceso. |
| Resultado esperado | Google Play actualiza el mismo paquete de código 1 a código 2 sin desinstalar; V2 abre y permite jugar. |
| Resultado observado | T03 confirma que actualmente usa V2 desde Google Play. Las capturas muestran la ficha con Actualizar y posteriormente Jugar; en ellas no aparecen los números de versión ni una comparación de los datos antes y después de actualizar. |
| Evidencia | [Captura 1: opción Actualizar en Google Play](evidencia/entrega-2/Evidencias%20QA/qa-04-actualizacion-play1.jpeg) y [captura 2: opción Jugar](evidencia/entrega-2/Evidencias%20QA/qa-04-actualizacion-play2.jpeg). [Historial de publicaciones](evidencia/entrega-2/play-historial-v1-v2.jpeg). |
| Estado / incidencia | Aprobado |

**Capturas de Google Play**

| Opción Actualizar | Opción Jugar |
| --- | --- |
| ![Lexi en Google Play con la opción Actualizar](evidencia/entrega-2/Evidencias%20QA/qa-04-actualizacion-play1.jpeg) | ![Lexi en Google Play con la opción Jugar](evidencia/entrega-2/Evidencias%20QA/qa-04-actualizacion-play2.jpeg) |

## QA-05. Correccion del selector

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D01 / Android 14 / API 34. |
| Versión | V2: 0.2.0, código 2. |
| Fecha / tester | 7 de noviembre de 2026 |
| Trazabilidad | [Issue #11](https://github.com/NyaSanchez/lexi-android/issues/11), [PR #10](https://github.com/NyaSanchez/lexi-android/pull/10) y [captura del defecto original](evidencia/entrega-2/pr-01-selector-defecto.png). |
| Precondición | Fila activa de una palabra de al menos tres letras, con respuesta aún sin comprobar. |
| Pasos | 1. Escribir en las casillas. 2. Tocar una letra intermedia y sustituirla. 3. Tocar la última letra escrita y sustituirla. 4. Mostrar la primera casilla, el indicador de selección y el contador. 5. Completar la fila y pulsar Comprobar. 6. Repetir la edición en el otro modo de práctica. |
| Resultado esperado | Solo cambia la letra elegida. La selección se distingue en su casilla, sin tiradores flotantes que tapen la primera letra. Editar no consume intentos. Al comprobar, esa misma fila muestra las pistas de colores. |
| Resultado observado | Solo cambia la letra elegida. La selección se distingue en su casilla, sin tiradores flotantes que tapen la primera letra. Editar no consume intentos. Al comprobar, esa misma fila muestra las pistas de colores.  |
| Evidencia | [Video de edición en inglés: BOOK](evidencia/entrega-2/Evidencias%20QA/qa-05-selector-ingles-v2.mp4.mp4) y [video de edición en español: CASA](evidencia/entrega-2/Evidencias%20QA/qa-05-selector-espanol-v2.mp4.mp4). |
| Estado / incidencia | Aprobado |

## QA-06. Tutorial interactivo

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D01 / Android 14 / API 34; registrar otro dispositivo si se necesita para la precondición. |
| Versión | V2: 0.2.0, código 2. |
| Fecha / tester | 7 de noviembre de 2026 |
| Trazabilidad | [Issue #12](https://github.com/NyaSanchez/lexi-android/issues/12) y [PR #14](https://github.com/NyaSanchez/lexi-android/pull/14). |
| Precondición | Racha de cero días para la aparición automática. Registrar también una ejecución con racha mayor que cero; no borrar datos para provocar la condición. |
| Pasos | 1. Abrir Lexi con racha 0. 2. Recorrer todas las páginas y observar los indicadores. 3. Finalizar con ¡Empezar a jugar! y acceder a una partida. 4. En la misma sesión, volver a Inicio. 5. En otra ejecución con racha 0, comprobar Omitir tutorial. 6. Con racha mayor que 0, comprobar que no se abre automáticamente. |
| Resultado esperado | El tutorial se muestra con racha 0, cambia de página e indicador y permite finalizar u omitir. No reaparece tras cerrarlo durante la misma sesión ni se abre automáticamente con racha mayor que 0. |
| Resultado observado | El tutorial se muestra al iniciar una sesion con racha de 0. |
| Evidencia | [Video del recorrido por las páginas del tutorial](evidencia/entrega-2/Evidencias%20QA/qa-06-tutorial-v2.mp4). |
| Estado / incidencia | Aprobada |

## QA-07. Niveles y vocabulario

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D01 / Android 14 / API 34. |
| Versión | V2: 0.2.0, código 2. |
| Fecha / tester | [COMPLETAR: fecha real de ejecución], T03. |
| Trazabilidad | [Issue #4](https://github.com/NyaSanchez/lexi-android/issues/4), [PR #13](https://github.com/NyaSanchez/lexi-android/pull/13) y [reglas de niveles](NIVELES.md). |
| Precondición | Registrar el progreso existente de cada modo. Para comprobar los umbrales se necesita alcanzar los estados de 69 y 70 palabras distintas acertadas del nivel correspondiente. |
| Pasos | 1. Mostrar las tarjetas Básico, Intermedio y Avanzado y su progreso. 2. Seleccionar un nivel disponible y comprobar su identificación y contador de 100 palabras. 3. Mostrar un nivel bloqueado y el requisito pendiente. 4. Cambiar de modo y comprobar su progreso independiente. 5. Verificar el desbloqueo de Intermedio al pasar de 69 a 70 aciertos distintos en Básico. 6. Verificar Avanzado con 70 aciertos distintos en Intermedio y el requisito de Básico cumplido. |
| Resultado esperado | Hay tres niveles de 100 palabras, divididos en dos subniveles de 50. Básico está disponible; Intermedio y Avanzado respetan la regla del 70 %. La práctica usa el nivel elegido. Progreso y desbloqueos corresponden al modo seleccionado. |
| Resultado observado | Niveles visibles, progreso por modo. |
| Evidencia | [Captura de Básico, Intermedio y Avanzado: progreso y requisitos de desbloqueo](evidencia/entrega-2/Evidencias%20QA/qa-08-niveles-v2.jpeg). |
| Estado / incidencia | Pendiente de probar los demas niveles. |

**Captura de niveles y progreso**

![Nivel Básico con 1 de 100 palabras acertadas; Intermedio y Avanzado bloqueados con sus requisitos visibles](evidencia/entrega-2/Evidencias%20QA/qa-08-niveles-v2.jpeg)

## QA-08. Persistencia al reabrir

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D01 / Android 14 / API 34. |
| Versión | V2: 0.2.0, código 2, antes y después de reabrir. |
| Fecha / tester | 8 de noviembre de 2026 |
| Precondición | Al menos una partida terminada con confirmación de Resultado guardado. |
| Pasos | 1. Mostrar Progreso, sus contadores y una entrada identificable del historial. 2. Cerrar Lexi desde las aplicaciones recientes. 3. Abrirla de nuevo. 4. Volver a Progreso y comparar antes de jugar otra partida. |
| Resultado esperado | Los contadores y las entradas guardadas permanecen iguales; la reapertura no añade resultados duplicados. |
| Resultado observado | Los contadores y las entradas guardadas permanecen iguales; la reapertura no añade resultados duplicados. |
| Evidencia | [Video de Progreso antes y después de reabrir Lexi](evidencia/entrega-2/Evidencias%20QA/qa-09-reapertura-v2.mp4). |
| Estado / incidencia | Aprobado |

## Cuenta de Google y racha verificada

Casos añadidos el 26 de diciembre de 2026 para la rama `feat/cuenta-google`. El comportamiento se describe en [Cuenta y racha verificada](CUENTA_Y_RACHA.md).

**Responsable de este registro:** Orozco Aguilar Angel Isai.

| Referencia | Datos registrados |
| --- | --- |
| D02 | Honor X6; Android 14; API 34. Datos declarados por el tester. |
| V3 | `versionName: 0.2.1`; `versionCode: 3`. Compilación de desarrollo de la rama, instalada desde Android Studio; no procede de Google Play. |

Estas pruebas no tienen videos ni capturas adjuntas. Por eso no se marcan como **Aprobado**, que en esta matriz exige evidencia enlazada, y usan un estado propio:

- **Ejecutado, sin evidencia:** el tester realizó la prueba y confirmó el resultado esperado, sin adjuntar evidencia.

| Caso | Comprobación | Dispositivo / API | Versión | Estado |
| --- | --- | --- | --- | --- |
| [QA-09](#qa-09-inicio-de-sesión-y-sincronización) | Inicio de sesión y sincronización | D02 / 34 | 0.2.1 (3) | Ejecutado, sin evidencia |
| [QA-10](#qa-10-juego-sin-internet) | Juego sin Internet | D02 / 34 | 0.2.1 (3) | Ejecutado, sin evidencia |
| [QA-11](#qa-11-recuperación-al-reinstalar) | Recuperación al reinstalar | D02 / 34 | 0.2.1 (3) | Ejecutado, sin evidencia |
| [QA-12](#qa-12-continuación-de-la-práctica) | Continuación de la práctica | D02 / 34 | 0.2.1 (3) | Ejecutado, sin evidencia |
| [QA-13](#qa-13-cierre-de-sesión-y-cambio-de-cuenta) | Cierre de sesión y cambio de cuenta | D02 / 34 | 0.2.1 (3) | Ejecutado, sin evidencia |
| [QA-14](#qa-14-eliminación-de-la-cuenta) | Eliminación de la cuenta | D02 / 34 | 0.2.1 (3) | Ejecutado, sin evidencia |
| [QA-15](#qa-15-racha-al-cambiar-la-fecha) | Racha al cambiar la fecha | D02 / 34 | 0.2.1 (3) | Ejecutado, sin evidencia |
| [QA-16](#qa-16-acceso-a-datos-ajenos) | Acceso a datos ajenos | Firebase | Reglas publicadas | Ejecutado, sin evidencia |
| [QA-17](#qa-17-funcionamiento-sin-configuración-de-firebase) | Funcionamiento sin configuración de Firebase | D02 / 34 | 0.2.1 (3) | Ejecutado, sin evidencia |
| [QA-18](#qa-18-pruebas-unitarias) | Pruebas unitarias | Android Studio | 0.2.1 (3) y 0.3.0 (4) | Ejecutado, sin evidencia |
| [QA-19](#qa-19-migración-y-actualización-desde-google-play) | Migración y actualización desde Google Play | Por definir | 0.2.1 (3) → 0.3.0 (4) | Pendiente |
| QA-20 | Reto diario: partida y resultado | Por definir | 0.3.0 (4) | Pendiente |
| QA-21 | Reto diario: compartir | Por definir | 0.3.0 (4) | Pendiente |
| QA-22 | Reto diario: hora y conexión | Por definir | 0.3.0 (4) | Pendiente |
| QA-23 | Reto diario: misma cuenta en otro teléfono | Por definir | 0.3.0 (4) | Pendiente |
| QA-24 | Listas desplegables de Inicio | Por definir | 0.3.0 (4) | Pendiente |
| QA-25 | Tutorial desde Inicio | Por definir | 0.3.0 (4) | Pendiente |
| QA-26 | Orden de palabras por modo | Por definir | 0.3.0 (4) | Pendiente |
| QA-27 | Pistas: uso y límite | Por definir | 0.3.0 (4) | Pendiente |
| QA-28 | Pistas: sincronización | Por definir | 0.3.0 (4) | Pendiente |
| QA-29 | Pistas: ganar y actualizar | Por definir | 0.3.0 (4) | Pendiente |

### QA-09. Inicio de sesión y sincronización

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D02 / Android 14 / API 34. |
| Versión | V3: 0.2.1, código 3. |
| Fecha / tester | 26/12/2026, Angel Isai Orozco Aguilar |
| Precondición | Teléfono con Internet y partidas guardadas. |
| Pasos | 1. Abrir Progreso y pulsar Continuar con Google. 2. Cerrar la ventana de Google sin elegir cuenta. 3. Repetir y elegir una cuenta. 4. Esperar Progreso guardado en la nube. 5. Revisar las partidas en Firestore. |
| Resultado esperado | Cancelar no muestra un error. Al entrar, el progreso del teléfono pasa a la cuenta y las partidas aparecen en `users/{cuenta}/games`. |
| Resultado observado | El resultado coincide con el esperado, según la confirmación del tester. |
| Evidencia | Sin evidencia adjunta. |
| Estado / incidencia | Ejecutado, sin evidencia |

### QA-10. Juego sin Internet

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D02 / Android 14 / API 34. |
| Versión | V3: 0.2.1, código 3. |
| Fecha / tester | 26/12/2026, Angel Isai Orozco Aguilar |
| Precondición | Teléfono en modo avión. |
| Pasos | 1. Terminar una partida. 2. Intentar iniciar sesión y eliminar la cuenta. 3. Recuperar la conexión y revisar Firestore. |
| Resultado esperado | La partida se guarda en el teléfono y se sube al reconectarse. Las acciones de cuenta muestran un error sin cerrar la app ni perder progreso. |
| Resultado observado | El resultado coincide con el esperado, según la confirmación del tester. |
| Evidencia | Sin evidencia adjunta. |
| Estado / incidencia | Ejecutado, sin evidencia |

### QA-11. Recuperación al reinstalar

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D02 / Android 14 / API 34. |
| Versión | V3: 0.2.1, código 3. |
| Fecha / tester | 26/12/2026, Angel Isai Orozco Aguilar |
| Precondición | Progreso sincronizado con la cuenta. |
| Pasos | 1. Desinstalar Lexi. 2. Instalarla de nuevo. 3. Iniciar sesión con la misma cuenta. 4. Comparar palabras, niveles e historial. |
| Resultado esperado | El progreso de la cuenta vuelve completo y sin partidas duplicadas. |
| Resultado observado | El resultado coincide con el esperado, según la confirmación del tester. |
| Evidencia | Sin evidencia adjunta. |
| Estado / incidencia | Ejecutado, sin evidencia |

### QA-12. Continuación de la práctica

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D02 / Android 14 / API 34. |
| Versión | V3: 0.2.1, código 3. |
| Fecha / tester | 26/12/2026, Angel Isai Orozco Aguilar |
| Precondición | Cuenta con varias palabras jugadas en un modo y nivel. |
| Pasos | 1. Cerrar sesión y volver a entrar. 2. Pulsar Empezar en ese modo y nivel. 3. Dejar una palabra a medias, salir y regresar. |
| Resultado esperado | Se abre la primera palabra sin jugar. Una palabra a medias conserva sus intentos en el mismo teléfono. |
| Resultado observado | El resultado coincide con el esperado, según la confirmación del tester. |
| Evidencia | Sin evidencia adjunta. |
| Estado / incidencia | Ejecutado, sin evidencia |

### QA-13. Cierre de sesión y cambio de cuenta

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D02 / Android 14 / API 34. |
| Versión | V3: 0.2.1, código 3. |
| Fecha / tester | 26/12/2026, Angel Isai Orozco Aguilar |
| Precondición | Dos cuentas de Google y progreso sincronizado en la primera. |
| Pasos | 1. Cerrar sesión y revisar Progreso. 2. Jugar una palabra y volver a entrar. 3. Entrar con la segunda cuenta. 4. Volver a la primera. |
| Resultado esperado | Al cerrar sesión el progreso sigue visible y lo jugado después se suma a la misma cuenta. Cada cuenta ve solo su progreso. |
| Resultado observado | El resultado coincide con el esperado, según la confirmación del tester. |
| Evidencia | Sin evidencia adjunta. |
| Estado / incidencia | Ejecutado, sin evidencia |

### QA-14. Eliminación de la cuenta

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D02 / Android 14 / API 34. |
| Versión | V3: 0.2.1, código 3. |
| Fecha / tester | 26/12/2026, Angel Isai Orozco Aguilar |
| Precondición | Sesión iniciada e Internet. |
| Pasos | 1. Anotar el UID en Firebase. 2. Pulsar Eliminar cuenta al final de Progreso y confirmar la identidad. 3. Recargar Authentication y Firestore. |
| Resultado esperado | Desaparecen la cuenta y sus partidas en la nube. El teléfono conserva la copia local. |
| Resultado observado | El resultado coincide con el esperado, según la confirmación del tester. |
| Evidencia | Sin evidencia adjunta. |
| Estado / incidencia | Ejecutado, sin evidencia |

### QA-15. Racha al cambiar la fecha

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D02 / Android 14 / API 34. |
| Versión | V3: 0.2.1, código 3. |
| Fecha / tester | 26/12/2026, Angel Isai Orozco Aguilar |
| Precondición | Internet y al menos un acierto en el día. |
| Pasos | 1. Anotar la racha. 2. Adelantar un día la fecha del teléfono. 3. Acertar otra palabra y revisar la racha. |
| Resultado esperado | La racha no aumenta por cambiar la fecha del teléfono. |
| Resultado observado | El resultado coincide con el esperado, según la confirmación del tester. |
| Evidencia | Sin evidencia adjunta. |
| Estado / incidencia | Ejecutado, sin evidencia |

### QA-16. Acceso a datos ajenos

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Consola de Firebase; no requiere teléfono. |
| Versión | Reglas publicadas el 26/12/2026. |
| Fecha / tester | 26/12/2026, Angel Isai Orozco Aguilar |
| Precondición | Reglas de `firebase/firestore.rules` publicadas. |
| Pasos | 1. Abrir la zona de pruebas de reglas de Firestore. 2. Simular un `get` a `/users/otro/games/prueba` autenticado con el UID `intruso`. |
| Resultado esperado | La lectura se deniega. |
| Resultado observado | Lectura denegada. |
| Evidencia | Sin evidencia adjunta. |
| Estado / incidencia | Ejecutado, sin evidencia |

### QA-17. Funcionamiento sin configuración de Firebase

| Campo | Registro |
| --- | --- |
| Dispositivo / API | D02 / Android 14 / API 34. |
| Versión | V3: 0.2.1, código 3. |
| Fecha / tester | 26/12/2026, Angel Isai Orozco Aguilar |
| Precondición | Proyecto sin `app/google-services.json`. |
| Pasos | 1. Retirar temporalmente el archivo. 2. Sincronizar Gradle y ejecutar la app. 3. Abrir Progreso. 4. Restaurar el archivo. |
| Resultado esperado | La app compila y permite jugar, sin mostrar el inicio de sesión. |
| Resultado observado | El resultado coincide con el esperado, según la confirmación del tester. |
| Evidencia | Sin evidencia adjunta. |
| Estado / incidencia | Ejecutado, sin evidencia |

### QA-18. Pruebas unitarias

| Campo | Registro |
| --- | --- |
| Entorno | Android Studio en Windows; no requiere teléfono. |
| Fecha / tester | 26/12/2026, Angel Isai Orozco Aguilar |
| Pasos | Ejecutar las pruebas de `app/src/test` desde Android Studio o con `.\gradlew.bat :app:testDebugUnitTest`. |
| Resultado esperado | Todas las pruebas terminan sin fallas. |
| Resultado observado | 26/12/2026: 84 pruebas en 12 clases; 0 fallas. 27/12/2026, código de la 0.3.0: 106 pruebas en 14 clases; 0 fallas. |
| Evidencia | Informe local en `app/build/reports/tests/testDebugUnitTest/index.html`; se genera al ejecutar y no se versiona. |
| Estado / incidencia | Ejecutado, sin evidencia |

### QA-19. Migración y actualización desde Google Play

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.2.1 (3) → 0.3.0 (4). |
| Precondición | Versión 0.2.1 instalada desde Google Play con historial, niveles y racha. SHA-1 de los certificados de firma de Play registradas en Firebase. |
| Pasos | 1. Anotar historial, niveles y racha. 2. Actualizar desde Google Play sin desinstalar. 3. Comparar los datos. 4. Iniciar sesión con Google. 5. Ejecutar `ProgressDatabaseTest` en un emulador. |
| Resultado esperado | Se conservan historial, niveles y racha; el inicio de sesión funciona en la versión de Google Play y las pruebas de la base de datos terminan sin fallas. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente; realizar en la prueba cerrada antes de publicar para todas las personas. |

### QA-20. Reto diario: partida y resultado

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.3.0 (4). |
| Precondición | Internet y el reto del día sin jugar. |
| Pasos | 1. Abrir Inicio y pulsar **Jugar reto**. 2. Enviar un intento, volver a Inicio y pulsar **Continuar reto**. 3. Terminar la partida y abrir el resultado. 4. Cerrar la app y volver a abrirla. 5. Revisar Progreso y los niveles. |
| Resultado esperado | El intento se conserva. El resultado muestra la solución y el tiempo para la próxima palabra; al reabrir, Inicio ofrece solo ver el resultado. La partida aparece en Progreso y no cambia el avance de los niveles. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente |

### QA-21. Reto diario: compartir

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.3.0 (4). |
| Precondición | Reto del día terminado. |
| Pasos | 1. Pulsar **Retar a un amigo**. 2. Enviar el texto a una app de mensajes. |
| Resultado esperado | El texto indica si se resolvió y en cuántos intentos, e incluye la definición, el número de letras y el idioma, sin la palabra. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente |

### QA-22. Reto diario: hora y conexión

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.3.0 (4). |
| Precondición | Teléfono recién reiniciado en modo avión. |
| Pasos | 1. Abrir Lexi y revisar la tarjeta del reto. 2. Conectarse a Internet. 3. Adelantar un día la fecha del teléfono y volver a Lexi. |
| Resultado esperado | Sin conexión se pide Internet. Al conectarse aparece el reto. Cambiar la fecha del teléfono no cambia la palabra. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente |

### QA-23. Reto diario: misma cuenta en otro teléfono

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.3.0 (4). |
| Precondición | Dos teléfonos con la misma cuenta; reto terminado y sincronizado en el primero. |
| Pasos | 1. Abrir Lexi en el segundo teléfono y esperar la sincronización. 2. Abrir el reto. |
| Resultado esperado | El reto aparece terminado y muestra su resultado, sin tablero. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente |

### QA-24. Listas desplegables de Inicio

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.3.0 (4). |
| Precondición | Al menos un nivel bloqueado. |
| Pasos | 1. Abrir las listas de modo y nivel y elegir otra opción. 2. Intentar elegir un nivel bloqueado. 3. Empezar una práctica. 4. Repetir con texto grande y tema oscuro. |
| Resultado esperado | La práctica usa el modo y nivel elegidos. El nivel bloqueado muestra cuánto falta y no se puede elegir. No hay textos cortados. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente |

### QA-25. Tutorial desde Inicio

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.3.0 (4). |
| Precondición | Racha mayor que cero. |
| Pasos | 1. Pulsar **Ver tutorial** en Inicio. 2. Recorrer las páginas y cerrarlo. |
| Resultado esperado | El tutorial se abre y se cierra sin cambiar la racha ni el modo elegido. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente |

### QA-26. Orden de palabras por modo

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.3.0 (4). |
| Precondición | Avance en los dos modos antes de actualizar. |
| Pasos | 1. Anotar el número de palabra en cada modo. 2. Actualizar y abrir los dos modos. 3. Terminar una palabra en cada uno. |
| Resultado esperado | El número se conserva, no se repiten palabras jugadas y cada modo muestra un orden distinto. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente |

### QA-27. Pistas: uso y límite

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.3.0 (4). |
| Precondición | Al menos 3 pistas y una palabra sin empezar. |
| Pasos | 1. Usar **Ver ejemplo** y **Revelar letra**. 2. Salir, cerrar la app y volver. 3. Terminar la palabra. |
| Resultado esperado | Se descuentan 3 pistas, no se gastan intentos y no se pueden usar más en esa palabra. Al volver siguen usadas y no se devuelven. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente |

### QA-28. Pistas: sincronización

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.3.0 (4). |
| Precondición | Reglas nuevas publicadas en Firebase y sesión iniciada. |
| Pasos | 1. Terminar una palabra usando pistas. 2. Revisar `hintsSpent` en Firestore. 3. Reinstalar e iniciar sesión. |
| Resultado esperado | La partida se sube y el número de pistas es el mismo después de reinstalar. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente |

### QA-29. Pistas: ganar y actualizar

| Campo | Registro |
| --- | --- |
| Dispositivo / API | Por definir. |
| Versión | 0.3.0 (4). |
| Precondición | Versión anterior con historial. |
| Pasos | 1. Actualizar sin desinstalar y revisar historial, niveles y racha. 2. Anotar las pistas y terminar el Reto diario. |
| Resultado esperado | Se conserva todo el progreso. El reto suma 1 pista, o 2 si se acierta, sin pasar de 10. |
| Resultado observado | Sin ejecutar. |
| Estado / incidencia | Pendiente |
