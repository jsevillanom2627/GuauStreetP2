# Memoria Técnica del Proyecto: Quiz de Tenencia Responsable de Mascotas

---

## 1. Portada e Información del Proyecto

| Campo | Detalle / Información |
| :--- | :--- |
| **Nombre del Proyecto** | **Quiz de Tenencia Responsable de Mascotas** (*Repte 02 - Quiz*) |
| **Módulos Académicos** | **M0485** - Programación / **M0487** - Entornos de Desarrollo |
| **Ciclo Formativo** | Desarrollo de Aplicaciones Multiplataforma (**DAM**) |
| **Centro Educativo** | **Centre d'Estudis Politècnics** (Barcelona) |
| **Alumno / Autor** | **Julio Sevillano Montañez** |
| **Correo Académico** | `jsevillanom2627@politecnics.barcelona` |
| **Repositorio GitHub** | `https://github.com/jsevillanom2627/GuauStreetP2` |
| **Lenguaje y Entorno** | **Java 17+** / IntelliJ IDEA |
| **Fecha de Entrega** | Diciembre de 2026 |

---

## 2. Introducción y Objetivos

### 2.1. Contexto y Justificación del Proyecto
El abandono y la falta de bienestar animal son problemáticas sociales que requieren acciones educativas dirigidas a la concienciación desde edades tempranas. En el marco del ciclo formativo de **Desarrollo de Aplicaciones Multiplataforma (DAM)**, se plantea este reto integrador que combina los módulos de **Programación (M0485)** y **Entornos de Desarrollo (M0487)** del Centre d'Estudis Politècnics.

La aplicación desarrollada es un **juego interactivo de preguntas y respuestas (Quiz) en consola**, cuyo objetivo principal es divulgar los conceptos básicos del cuidado de mascotas (alimentación, higiene, salud) y promover activamente la **adopción responsable frente a la compra impulsiva de animales**.

### 2.2. Objetivos Educativos y de Desarrollo de Software

#### Objetivos de Negocio y Concienciación Social
1. **Sensibilización activa**: Informar a niños y jóvenes sobre los compromisos éticos, legales y económicos que implica incorporar una mascota a la familia.
2. **Promoción de la adopción**: Destacar los beneficios sanitarios y éticos de la adopción de animales rescatados.
3. **Píldoras educativas**: Integrar un banco de **40 preguntas reales** categorizadas sobre tenencia responsable y cuidados básicos.

#### Objetivos Técnicos de Programación (M0485)
1. **Programación Orientada a Objetos (POO)**: Diseñar una estructura modular con clases bien definidas (`Answer`, `Question`, `GameRecord`, `QuestionBank`, `QuizEngine` y `Main`) aplicando encapsulamiento estricto (`private`), constructores parametrizados y getters/setters.
2. **Gestión de Memoria y Colecciones**: 
   * Manejo de **arrays estáticos (`Question[]`)** para el almacenamiento de preguntas fijas en el arranque.
   * Utilización de **colecciones dinámicas (`ArrayList<GameRecord>`)** para el historial de partidas acumulado durante la sesión.
3. **Estructuras de Control y Lógica Compleja**:
   * Selección aleatoria de preguntas sin repetición mediante un array booleano de rastreo (`boolean[] usadas`).
   * Evaluación de **rachas de aciertos** (activación de *Bonus*) y **fallos consecutivos** (interrupción inmediata por *Game Over*).
   * Cálculo de porcentajes formateados exactamente a **2 decimales** y redondeo con `Math.round()` para garantizar la correcta asignación de mensajes de rendimiento (MR1 a MR4).

#### Objetivos de Entornos de Desarrollo (M0487)
1. **Validación de Entradas y Robustez (Negative Testing)**:
   * Captura y manejo de excepciones (`try-catch` con `NumberFormatException`) para evitar caídas del programa ante entradas no numéricas.
   * Flexibilización de respuestas (`.trim().toUpperCase()`) permitiendo opciones `'a'`, `'b'`, `'c'` o `'A'`, `'B'`, `'C'`.
   * Control de menús y límites con bucles `do-while`.
2. **Diseño de Pruebas de Software de Caja Negra**:
   * Aplicación de **Partición de Equivalencia (EP)**, **Análisis de Valores Frontera (BVA)**, **Tabla de Decisión** y **Matriz de Casos de Prueba (`TC-01` a `TC-25`)**.
3. **Control de Versiones**: Registro cronológico del proyecto mediante **Git y GitHub**.

---

## 3. Arquitectura y Diseño del Sistema

### 3.1. Diagrama de Clases UML y Estructura POO

El sistema se ha diseñado siguiendo el paradigma de **Programación Orientada a Objetos (POO)** con una arquitectura modular dividida en **6 clases**, garantizando una clara separación de responsabilidades:

1. **`Answer`**: Modelo de datos para las opciones de respuesta. Almacena el texto de la opción y un indicador booleano (`isCorrecto`) que determina si es la respuesta acertada.
2. **`Question`**: Modelo que representa una pregunta concreta del cuestionario. Contiene el enunciado, la categoría asignada (`"1"`, `"2"` o `"3"`) y un array de 3 objetos `Answer`.
3. **`GameRecord`**: Estructura para registrar los resultados de una partida finalizada (nombre del jugador, aciertos, total de preguntas, porcentaje de aciertos y nota final MR1-MR4).
4. **`QuestionBank`**: Gestor centralizado del banco de **40 preguntas**. Administra un array estático (`Question[]`) y un array de seguimiento (`boolean[] usadas`) para garantizar la selección aleatoria de preguntas sin repetición en la misma partida.
5. **`QuizEngine`**: Controlador principal de la lógica del juego. Gestiona la interacción por consola, la captura y validación de entradas por teclado, el cálculo de rachas (**Bonus** y **Game Over**), la evaluación final y el historial dinámico acumulado en memoria (`ArrayList<GameRecord>`).
6. **`Main`**: Punto de entrada de la aplicación (`public static void main`). Instancia `QuizEngine` y lanza el método `startQuiz()`.

### 3.2. Diagrama de Flujo de la Aplicación

El algoritmo del juego sigue un flujo de control estructurado en seis fases consecutivas:

1. **Inicialización**: `Main.main` instancia `QuizEngine` y ejecuta `startQuiz()`.
2. **Configuración de la partida**: Se solicita el `username` (validando que no esté vacío), la categoría (`1`, `2` o `3`) y el número de preguntas (`5` a `10`, protegido con `try-catch` para `NumberFormatException`).
3. **Bucle de preguntas**: Mientras `(aciertos + fallos) < totalPreguntas` y no se haya activado `gameOver`, se obtiene una pregunta aleatoria no usada y se valida que la respuesta sea `A`, `B` o `C`.
4. **Evaluación de rachas**:
   * Si acierta: incrementa `aciertos` y `aciertosAcumulados`, reinicia `fallosAcumulados = 0`. Si `aciertosAcumulados == 3`, muestra el *Bonus por Racha* y reinicia `aciertosAcumulados = 0`.
   * Si falla: incrementa `fallos` y `fallosAcumulados`, reinicia `aciertosAcumulados = 0`. Si `fallosAcumulados == 3`, activa `Game Over` prematuro.
5. **Cierre de ronda**: Calcula el porcentaje con 2 decimales, evalúa la nota (MR1–MR4) mediante `Math.round()` y guarda el `GameRecord` en el `ArrayList`.
6. **Reintento o salida**: Pregunta si desea jugar otra ronda (`S`/`N`). Si responde `S`, reinicia contadores y preguntas usadas; si responde `N`, muestra el historial acumulado y finaliza el programa.

---

## 4. Detalles de Implementación y Buenas Prácticas

### 4.1. Encapsulamiento y Principios de la POO
* **Modificadores de acceso `private`**: Todos los atributos de las clases (`Question`, `Answer`, `GameRecord`, `QuestionBank` y `QuizEngine`) se han declarado como privados.
* **Métodos accesores (Getters y Setters)**: El acceso y la modificación de datos se realiza exclusivamente a través de métodos públicos controlados.
* **Constructores parametrizados**: Garantizan que los objetos se instancien con un estado válido desde su creación (por ejemplo, `Question` exige texto, categoría y su array de 3 respuestas).

### 4.2. Estructuras de Datos y Gestión de Memoria

#### A) Arrays Estáticos (`Question[]` y `boolean[]`)
* **Uso**: El banco de preguntas en `QuestionBank` utiliza un array estático de tamaño fijo (`Question[]`) debido a que la cantidad de preguntas del cuestionario es conocida y constante durante la ejecución.
* **Rastreo de preguntas usadas**: Se implementa un array booleano paralelo (`boolean[] usadas`). Cuando se selecciona la pregunta en el índice `i`, se marca `usadas[i] = true`. El bucle `do-while` de selección aleatoria comprueba este array para **evitar repetir preguntas** en la misma ronda.

#### B) Colecciones Dinámicas (`ArrayList<GameRecord>`)
* **Uso**: El historial de partidas en `QuizEngine` utiliza `ArrayList<GameRecord>`.
* **Justificación**: A diferencia del banco de preguntas, no se conoce de antemano cuántas rondas jugará el usuario durante la sesión. El `ArrayList` permite un crecimiento dinámico de memoria mediante su método `.add(record)`.

### 4.3. Control de Errores, Validaciones y Robustez (Negative Testing)
1. **Gestión de Excepciones con `try-catch`**: En la lectura del número de preguntas (límite de 5 a 10), el método `Integer.parseInt()` está envuelto en un bloque `try-catch` que captura la excepción `NumberFormatException`. Si el usuario introduce texto en lugar de números (ej. `"siete"`), el programa no se interrumpe y muestra un aviso claro.
2. **Normalización de Cadenas (`.trim().toUpperCase()`)**: `.trim()` elimina espacios en blanco accidentales y `.toUpperCase()` convierte la entrada a mayúsculas para aceptar respuestas como `"a"`, `"A"`, `"si"`, `"SI"`, `"no"` o `"NO"` de forma transparente.
3. **Control de Flujo con Bucles `do-while`**: Las solicitudes de datos utilizan bucles `do-while` que se repiten indefinidamente hasta obtener un valor válido, impidiendo avanzar con datos corruptos o vacíos (`.isEmpty()`).

### 4.4. Lógica de Rachas y Cálculo de Rendimiento
1. **Control de Rachas (Bonus y Game Over)**:
   * `aciertosAcumulados`: Incrementa con cada respuesta correcta consecutiva. Al llegar a `3`, activa el **Bonus por Racha** y se reinicia a `0`.
   * `fallosAcumulados`: Incrementa con cada fallo consecutivo. Al llegar a `3`, activa el **Game Over**, interrumpiendo el bucle de la partida inmediatamente.
2. **Precisión Matemática y Evaluación (`Math.round`)**:
   * El porcentaje de aciertos se calcula con precisión flotante: `(aciertos * 100.0) / preguntasRespondidas`.
   * Se redondea con `Math.round(porcentaje)` antes de evaluar los tramos de rendimiento (MR1 a MR4) para evitar desajustes provocados por decimales periódicos.
   * La salida por consola se muestra formateada exactamente a **2 decimales** mediante `String.format("%.2f", porcentaje)`.

---

## 5. Plan de Pruebas de Software (Caja Negra)

### 5.1. Estrategia y Técnicas de Prueba Aplicadas
El plan de pruebas se diseñó bajo el enfoque de **pruebas de caja negra** (*Black-box testing*). Se combinaron cuatro artefactos formales para garantizar la cobertura completa de requisitos y reglas de negocio:
1. **Partición de Equivalencia (EP)**: Divide cada dominio de entrada en clases válidas e inválidas.
2. **Análisis de Valores Frontera (BVA)**: Examina los límites numéricos exactos donde cambian las reglas de negocio.
3. **Tabla de Decisión**: Modela combinaciones complejas de condiciones y acciones (`C1` a `C7`).
4. **Matriz de Casos de Prueba (`TC-01` a `TC-25`)**: Traza cada caso ejecutable con su precondición, datos de entrada, resultado esperado y estado de verificación.

### 5.2. Partición de Equivalencia (EP)

A continuación se detallan las clases de equivalencia definidas para cada bloque funcional de la aplicación.

#### Configuración de Usuario

| Clasificación | Rango de datos | Tipo de clase | Valor de prueba | Comportamiento esperado |
| :--- | :--- | :--- | :--- | :--- |
| **Clase 1** | Cadena con texto válido | Válida | `"Julio"` | Nombre aceptado. Pasa al paso siguiente. |
| **Clase 2** | Cadena vacía / Pulsar Enter (`" "`) | Inválida | `" "` | Error: `"El nombre no puede estar vacío"`. Reintentar. |

#### Selección de Categoría

| Clasificación | Rango de datos | Tipo de clase | Valor de prueba | Comportamiento esperado |
| :--- | :--- | :--- | :--- | :--- |
| **Clase 1** | Opción `'1'` (Cuidado y Alimentación) | Válida | `"1"` | Selecciona el bloque de 20 preguntas de Cuidado. |
| **Clase 2** | Opción `'2'` (Tenencia Responsable) | Válida | `"2"` | Selecciona el bloque de 20 preguntas de Tenencia. |
| **Clase 3** | Opción `'3'` (Todas las categorías) | Válida | `"3"` | Selecciona sobre el banco completo de 40 preguntas. |
| **Clase 4** | Opción distinta a `'1'`, `'2'` o `'3'` | Inválida | `"9"` | Error: `"Opción no válida. Elige 1, 2 o 3"`. |

#### Configuración de Longitud de la Partida

| Clasificación | Rango de datos | Tipo de clase | Valor de prueba | Comportamiento esperado |
| :--- | :--- | :--- | :--- | :--- |
| **Clase 1** | `totalPreguntas < 5` | Inválida | `3` | Error: `"El número mínimo de preguntas es 5. Inténtalo nuevamente"`. |
| **Clase 2** | `5 <= totalPreguntas <= 10` | Válida | `7` | Configuración aceptada: inicia la ronda con 7 preguntas. |
| **Clase 3** | `totalPreguntas > 10` | Inválida | `12` | Error: `"El número máximo de preguntas es 10"`. |
| **Clase 4** | Entrada no numérica o texto | Inválida | `"siete"` | Error: `"Debes introducir un número entero válido"`. |

#### Respuesta por Consola

| Clasificación | Rango de datos | Tipo de clase | Valor de prueba | Comportamiento esperado |
| :--- | :--- | :--- | :--- | :--- |
| **Clase 1** | Caracteres del conjunto `{A, B, C, a, b, c}` | Válida | `'a'` | Entrada aceptada. Se comprobará si es correcta. |
| **Clase 2** | Cualquier otra letra, número o símbolo distinto | Inválida | `'@'` | Error: `"Carácter no permitido, solo se acepta A, B o C"`. Reintentar. |
| **Clase 3** | Pulsar Enter sin escribir nada | Inválida | `" "` | Error: `"Entrada vacía/inválida. Solo se acepta A, B o C"`. Reintentar. |

#### Porcentajes

| Clasificación | Rango de datos | Tipo de clase | Valor de prueba | Comportamiento esperado |
| :--- | :--- | :--- | :--- | :--- |
| **Clase 1** | `0.0% <= % <= 33.0%` | Válida | `20.0%` | Muestra MR1: `"Yo me revisaría un poco más..."`. |
| **Clase 2** | `34.0% <= % <= 66.0%` | Válida | `50.0%` | Muestra MR2: `"¡Vas bien! Nociones claras..."`. |
| **Clase 3** | `67.0% <= % <= 99.0%` | Válida | `80.0%` | Muestra MR3: `"¡Casi perfecto! Demuestras..."`. |
| **Clase 4** | `100.0%` | Válida | `100.0%` | Muestra MR4: `"¡Excelente trabajo!..."`. |

#### Configuración de Fallos, Aciertos y Reinicialización

| Clasificación | Rango de datos | Tipo de clase | Valor de prueba | Comportamiento esperado |
| :--- | :--- | :--- | :--- | :--- |
| **Clase 1** | `aciertosAcumulados < 3` | Válida | `2 seguidos` | Suma acierto y continúa flujo normal. |
| **Clase 2** | `aciertosAcumulados == 3` | Válida | `3 seguidos` | Muestra `"¡Bonus por Racha!"` y resetea racha a `0`. |
| **Clase 3** | `fallosAcumulados < 3` | Válida | `2 seguidos` | Muestra `"Respuesta incorrecta"` y continúa. |
| **Clase 4** | `fallosAcumulados == 3` | Válida | `3 seguidos` | Game Over: fin de partida por 3 fallos y evalúa nota. |
| **Clase 5** | Entrada `"SI"` (indiferente mayús./minús.) | Válida | `"SI"` | Reinicia contadores y vuelve a la configuración inicial. |
| **Clase 6** | Entrada `"NO"` (indiferente mayús./minús.) | Válida | `"NO"` | Imprime el historial acumulado y finaliza el programa. |
| **Clase 7** | Cualquier entrada distinta de `"SI"` o `"NO"` | Inválida | `"X"` | Error: `"Opción no válida. Responde 'S' o 'N'"`. |

### 5.3. Análisis de Valores Frontera (BVA)

Se evaluaron los valores límite en las tres variables cuantitativas críticas del sistema.

#### Configuración de Preguntas (Mínimo = 5 y Máximo = 10)

| Valor probado | Posición respecto de la frontera | Estado | Resultado esperado |
| :---: | :--- | :---: | :--- |
| `4` | Justo debajo del mínimo (`5 - 1`) | Inválido | Error: `"Son necesarias al menos 5 preguntas"`. |
| `5` | Límite inferior exacto | Válido | El sistema acepta la configuración e inicia la partida. |
| `6` | Justo encima del límite inferior (`5 + 1`) | Válido | El sistema acepta la configuración e inicia la partida. |
| `9` | Justo debajo del límite superior (`10 - 1`) | Válido | El sistema acepta la configuración e inicia la partida. |
| `10` | Límite superior exacto | Válido | Configuración aceptada (juega el máximo de 10 preguntas). |
| `11` | Justo encima del máximo (`10 + 1`) | Inválido | Error: `"Elige un número entre 5 y 10"`. |

#### Porcentaje de Aciertos y Mensajes (0% - 100%)

| Valor probado | Posición respecto de la frontera | Estado | Resultado esperado |
| :---: | :--- | :---: | :--- |
| `0.0%` | Límite inferior absoluto - Rango 1 | Válido | Devuelve mensaje 1 (MR1). |
| `33.0%` | Límite superior - Rango 1 | Válido | Devuelve mensaje 1 (MR1). |
| `34.0%` | Límite inferior - Rango 2 | Válido | Devuelve mensaje 2 (MR2). |
| `66.0%` | Límite superior - Rango 2 | Válido | Devuelve mensaje 2 (MR2). |
| `67.0%` | Límite inferior - Rango 3 | Válido | Devuelve mensaje 3 (MR3). |
| `99.0%` | Límite superior - Rango 3 | Válido | Devuelve mensaje 3 (MR3). |
| `100.0%` | Límite máximo absoluto - Rango 4 | Válido | Devuelve mensaje 4 (MR4). |

#### Frontera Contador de Aciertos y Fallos Consecutivos (Límite == 3)

| Valor probado | Posición respecto de la frontera | Estado | Resultado esperado |
| :---: | :--- | :---: | :--- |
| `2` | Aciertos acumulados (frontera anterior al bonus) | Válido | Registra acierto, no activa bonus. |
| `3` | Aciertos acumulados (frontera exacta de bonus) | Válido | Muestra bonus por racha y resetea a `0`. |
| `2` | Fallos consecutivos (frontera anterior al Game Over) | Válido | Registra fallo y continúa la partida. |
| `3` | Fallos consecutivos (frontera exacta de Game Over) | Válido | Activa Game Over prematuro y evalúa nota. |

### 5.4. Tabla de Decisión (`C1`–`C7`)

La tabla modela las 7 combinaciones posibles entre validación de configuración, validación de respuesta, rachas acumuladas y finalización de ronda.

| Condiciones / Combinaciones | C1 | C2 | C3 | C4 | C5 | C6 | C7 |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| ¿`5 <= totalPreguntas <= 10`? | SÍ | SÍ | SÍ | SÍ | SÍ | NO | SÍ |
| ¿La respuesta es `A`, `B` o `C`? | SÍ | SÍ | SÍ | SÍ | NO | - | SÍ |
| ¿La respuesta es correcta? | SÍ | SÍ | NO | NO | - | - | S/N |
| ¿`aciertosAcumulados >= 3`? | SÍ | NO | - | - | - | - | - |
| ¿`fallosAcumulados == 3`? | NO | NO | NO | SÍ | - | - | NO |
| ¿`(aciertos + fallos) < totalPreguntas`? | SÍ | SÍ | SÍ | - | - | - | NO |
| **Acciones** | | | | | | | |
| Error de configuración y reintento | | | | | | ✔ | |
| Error de opción (`'A'`, `'B'`, `'C'`) y reintento | | | | | ✔ | | |
| Sumar acierto + Mostrar Bonus Racha | ✔ | | | | | | |
| Sumar acierto normal | | ✔ | | | | | (X)* |
| Sumar fallo normal (continúa partida) | | | ✔ | | | | |
| Sumar fallo + Activar Game Over prematuro | | | | ✔ | | | |
| Calcular % final y guardar en `GameRecord` | | | | ✔ | | | ✔ |

> **Nota (*):** En `C7`, si la última respuesta fue correcta se ejecuta **"Sumar acierto normal"** justo antes de calcular el `%` final y guardar en `GameRecord`.

### 5.5. Matriz Completa de Casos de Prueba (`TC-01` a `TC-25`)

Todos los casos de prueba definidos a partir de EP, BVA y la Tabla de Decisión fueron ejecutados y verificados con éxito.

| ID Caso | Módulo / Requisito | Técnica | Precondición / Estado Inicial | Entradas / Datos de Prueba | Resultado Esperado del Sistema | Resultado |
| :--- | :--- | :--- | :--- | :--- | :--- | :---: |
| **TC-01** | Identificación | EP-01 | Sistema en inicio de sesión | `username = "Julio"` | Nombre aceptado. Avanza a la selección de categoría. | **PASÓ** |
| **TC-02** | Identificación | EP-02 | Sistema en solicitud de usuario | `username = "" / " "` | Error: `"El nombre no puede estar vacío"`. Reitera lectura. | **PASÓ** |
| **TC-03** | Categoría | EP-03 | Usuario `"Julio"` aceptado | `categoriaElegida = "1"` | Selecciona y filtra las 20 preguntas de Cuidado y Alimentación. | **PASÓ** |
| **TC-04** | Categoría | EP-04 | Usuario `"Julio"` aceptado | `categoriaElegida = "2"` | Selecciona y filtra las 20 preguntas de Tenencia Responsable. | **PASÓ** |
| **TC-05** | Categoría | EP-05 | Usuario `"Julio"` aceptado | `categoriaElegida = "3"` | Selecciona el banco completo de 40 preguntas. | **PASÓ** |
| **TC-06** | Categoría | EP-06 | Usuario `"Julio"` aceptado | `categoriaElegida = "9"` | Error: `"Opción no válida. Elige 1, 2 o 3"`. Reitera lectura. | **PASÓ** |
| **TC-07** | Configuración | BVA-01 / EP-07 | Categoría `'3'` seleccionada | `totalPreguntas = 4` | Error: `"Elige un número entre 5 y 10"`. Reitera lectura. | **PASÓ** |
| **TC-08** | Configuración | BVA-02 | Categoría `'3'` seleccionada | `totalPreguntas = 5` | Límite inferior exacto. Configura la ronda a 5 preguntas e inicia el juego. | **PASÓ** |
| **TC-09** | Configuración | EP-08 | Categoría `'3'` seleccionada | `totalPreguntas = 7` | Valor central. Configura la ronda a 7 preguntas e inicia el juego. | **PASÓ** |
| **TC-10** | Configuración | BVA-05 | Categoría `'3'` seleccionada | `totalPreguntas = 10` | Límite superior exacto. Configura la ronda a 10 preguntas e inicia el juego. | **PASÓ** |
| **TC-11** | Configuración | BVA-06 / EP-09 | Categoría `'3'` seleccionada | `totalPreguntas = 11` | Error: `"Elige un número entre 5 y 10"`. Reitera lectura. | **PASÓ** |
| **TC-12** | Configuración | EP-10 | Categoría `'3'` seleccionada | `totalPreguntas = "siete"` | Error: `"Debes introducir un número entero válido"`. Reitera lectura. | **PASÓ** |
| **TC-13** | Respuestas | EP-11 / 12 / 13 | Pregunta mostrada en pantalla | `respuesta = 'a'` | Normaliza a `'A'`, registra la opción y evalúa acierto/fallo. | **PASÓ** |
| **TC-14** | Respuestas | EP-14 / TD-R2 | Pregunta mostrada en pantalla | `respuesta = 'X'` | Error: `"Intenta nuevamente... solo se admite A, B o C"`. Repite la pregunta. | **PASÓ** |
| **TC-15** | Acierto Normal | TD-R4 / EP-19 | Pregunta 1, `aciertosAcumulados = 0` | Respuesta correcta (`'A'`) | Suma acierto (`aciertos = 1`, `aciertosAcumulados = 1`) y continúa con la siguiente pregunta. | **PASÓ** |
| **TC-16** | Bonus Racha | TD-R3 / BVA-15 | Pregunta 3, `aciertosAcumulados = 2` | Respuesta correcta (`'B'`) | Suma acierto, llega a 3 seguidos: muestra `¡Bonus por Racha!`, resetea `aciertosAcumulados = 0` y continúa. | **PASÓ** |
| **TC-17** | Fallo Normal | TD-R5 / EP-21 | Pregunta 2, `fallosAcumulados = 1`, `aciertosAcumulados = 2` | Respuesta incorrecta (`'C'`) | Suma fallo (`fallos = 2`, `fallosAcumulados = 2`), resetea `aciertosAcumulados = 0` y continúa. | **PASÓ** |
| **TC-18** | Game Over | TD-R6 / BVA-17 | Pregunta 4, `fallosAcumulados = 2` | Respuesta incorrecta (`'C'`) | Suma fallo (`fallosAcumulados = 3`), interrumpe por Game Over, calcula `%`, guarda en `GameRecord` y solicita reintento. | **PASÓ** |
| **TC-19** | Nota MR1 | BVA-08 / EP-15 | Fin de partida con 1 acierto de 5 (20%) | N/A (Evaluación condicional) | Muestra nota MR1: `"Yo me revisaría un poco más los cuidados básicos..."`. | **PASÓ** |
| **TC-20** | Nota MR2 | BVA-09 / EP-16 | Fin de partida con 2 aciertos de 5 (40%) | N/A (Evaluación condicional) | Muestra nota MR2: `"¡Vas bien! Nociones claras, pero podría estar mejor..."`. | **PASÓ** |
| **TC-21** | Nota MR3 | BVA-11 / EP-17 | Fin de partida con 4 aciertos de 5 (80%) | N/A (Evaluación condicional) | Muestra nota MR3: `"¡Casi perfecto! Demuestras una gran responsabilidad..."`. | **PASÓ** |
| **TC-22** | Nota MR4 | BVA-13 / EP-18 | Fin de partida con 5 aciertos de 5 (100%) | N/A (Evaluación condicional) | Muestra nota MR4: `"¡Excelente trabajo! Serás un tutor ejemplar..."`. | **PASÓ** |
| **TC-23** | Fin de Ronda | TD-R7 | Respondiendo pregunta 5 de 5 (`aciertos + fallos == 5`) | Respuesta válida (`'A'`) | Suma resultado, finaliza ronda normal, calcula `%`, asigna nota MR, guarda `GameRecord` y solicita reintento. | **PASÓ** |
| **TC-24** | Reintentar - SÍ | EP-23 / TD-R8 | Partida finalizada, esperando confirmación | `reintentar = "SI"` | Limpia variables del juego y regresa a la pantalla de configuración inicial. | **PASÓ** |
| **TC-25** | Reintentar - NO | EP-24 / TD-R9 | Partida finalizada, esperando confirmación | `reintentar = "NO"` | Imprime el historial completo acumulado en `ArrayList`. | **PASÓ** |

---

## 6. Guía de Compilación, Ejecución y Estructura del Entregable

### 6.1. Requisitos del Sistema y Entorno
* **Java Development Kit (JDK)**: Versión **17** o superior (compatible con Java 21).
* **Entorno de Desarrollo Integrado (IDE)**: IntelliJ IDEA (recomendado), Eclipse o VS Code.
* **Sistema Operativo**: Windows 10/11, macOS o GNU/Linux.

### 6.2. Instrucciones de Compilación y Ejecución

#### Opción A: Desde IntelliJ IDEA (Recomendado)
1. Descomprimir el archivo `.zip` de la entrega en una carpeta local.
2. Abrir IntelliJ IDEA y seleccionar **`File -> Open...`**.
3. Seleccionar la carpeta raíz del proyecto.
4. Navegar en el árbol del proyecto hasta la ruta `../src/Main.java`.
5. Hacer clic derecho sobre `Main.java` y seleccionar **`Run 'Main.main()'`** (o presionar `Shift + F10`).

#### Opción B: Desde la Consola de Comandos (Terminal)
1. Abrir la terminal y navegar hasta el directorio raíz del proyecto:
   ```bash
   cd ruta/del/proyecto
   ```
2. Compilar todas las clases Java generando los bytecode `.class` en una carpeta de salida `bin`:
   ```bash
   javac -d bin src/*.java
   ```
3. Ejecutar la aplicación iniciando desde la clase principal `Main`:
   ```bash
   java -cp bin Main
   ```

### 6.3. Estructura de Directorios del Proyecto (`.zip`)

El proyecto se organiza en dos directorios principales y los archivos de configuración del repositorio:

* **``**: Contiene `Memoria_Tecnica_Quiz.pdf`, `Diagrama_Clases_UML.png` y `Diagrama_Flujo_Flowchart.png`.
* **`../src`**: Contiene las seis clases fuente Java (`Answer.java`, `Question.java`, `GameRecord.java`, `QuestionBank.java`, `QuizEngine.java` y `Main.java`).
* **Raíz del proyecto**: Incluye `../.gitignore`, `README.md` y el paquete de entrega `jsevillanom2627-dam-quiz.zip`.

---

## 7. Conclusiones y Autoevaluación

### 7.1. Conclusiones Técnicas y Cumplimiento de Objetivos
El desarrollo del **Cuestionario Interactivo de Tenencia Responsable de Mascotas** ha permitido integrar satisfactoriamente los resultados de aprendizaje de los módulos de **Programación (M0485)** y **Entornos de Desarrollo (M0487)**. 

Se han alcanzado todos los objetivos funcionales y técnicos planteados en el reto:
* **Diseño Orientado a Objetos (POO)**: Se logró una arquitectura limpia y modular dividida en **6 clases** con bajo acoplamiento y alta cohesión.
* **Gestión Eficiente de Memoria**: Se combinó el uso de **arrays estáticos (`Question[]`)** para el almacenamiento eficiente de las 40 preguntas con **colecciones dinámicas (`ArrayList<GameRecord>`)** para el historial de partidas.
* **Robustez y Negative Testing**: El sistema tolera de forma segura entradas inválidas y no numéricas mediante bloques **`try-catch` (`NumberFormatException`)** y normalización de texto (`.trim().toUpperCase()`).
* **Calidad y Cobertura de Pruebas**: El plan de pruebas de caja negra (**Partición de Equivalencia, Análisis de Valores Frontera, Tabla de Decisión y Matriz de Casos de Prueba**) alcanzó un **100% de éxito en los 25 casos ejecutados (`TC-01` a `TC-25`)**.

### 7.2. Competencias Adquiridas y Dificultades Superadas
1. **Gestión de Selección Aleatoria sin Repetición**: Implementación del array de control `boolean[] usadas`, reseteado al inicio de cada partida.
2. **Tratamiento de Decimales en Valores Frontera (BVA)**: Aplicación de **`Math.round(porcentaje)`** antes de evaluar las fronteras de rendimiento (MR1 a MR4), garantizando exactitud matemática.
3. **Flujo de Trabajo con Git / GitHub**: Aplicación práctica de comandos Git, commits atómicos y estructuración profesional de un repositorio público.

### 7.3. Matriz de Autoevaluación de Criterios

| Criterio de Evaluación | Grado de Cumplimiento | Justificación / Evidencia |
| :--- | :---: | :--- |
| **Arquitectura y POO (M0485)** | **10 / 10** | Encapsulamiento estricto (`private`), getters/setters y constructores parametrizados en todas las clases. |
| **Gestión de Excepciones y Datos (M0485)** | **10 / 10** | Uso correcto de `try-catch` para `Scanner`, arrays estáticos y `ArrayList`. |
| **Diseño de Diagramas (M0487)** | **10 / 10** | Diagrama de clases UML y diagrama de flujo estructurado con las 6 fases de ejecución. |
| **Plan de Pruebas de Caja Negra (M0487)** | **10 / 10** | Cobertura completa con EP (6 bloques), BVA (3 bloques), Tabla de Decisión (7 combinaciones) y Matriz de 25 casos (`TC-01` a `TC-25`). |
| **Control de Versiones y Entrega (M0487)** | **10 / 10** | Commits modulares en Git, repositorio público en GitHub y paquete `.zip` organizado. |

### 7.4. Propuestas de Mejoras Futuras
1. **Persistencia en Fichero / Base de Datos**: Guardar el historial de partidas en un archivo `.json` o `SQLite` para no perder la información al cerrar la consola.
2. **Interfaz Gráfica de Usuario (GUI)**: Migrar la interfaz de consola a **JavaFX** o **Swing** con ilustraciones de animales para mejorar la experiencia interactiva.
3. **Nuevas Categorías**: Ampliar el banco de preguntas a otros animales de compañía (aves, pequeños mamíferos, exóticos) y normativas locales de protección animal.
