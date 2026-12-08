# Módulo 1. Introducción a DevSecOps en entornos regulados

**Curso:** DevSecOps para desarrolladores Java · **Duración presencial:** 30 minutos · **Nivel:** desarrolladores Java con experiencia básica en Git y Maven.

> Manual del alumno. Los ejemplos se realizan exclusivamente sobre SecureBank API, una aplicación financiera ficticia con datos sintéticos. El laboratorio no tiene autenticación de usuarios y no debe exponerse a Internet. Este material es formativo, no asesoramiento jurídico ni certificación de cumplimiento de DORA.

## 1. Introducción

Una aplicación puede compilar, superar los tests y cumplir su funcionalidad, pero permitir que alguien consulte datos que no debería ver. La seguridad no equivale a ausencia de errores de compilación: comprende la confidencialidad, integridad, disponibilidad y otros requisitos de protección del sistema.

DevSecOps incorpora la seguridad al trabajo cotidiano de desarrollo, operaciones y seguridad. En lugar de descubrir todos los problemas antes de desplegar, se diseñan controles desde el inicio, se ejecutan comprobaciones repetibles y se conserva evidencia de los resultados.

En el sector financiero una incidencia TIC puede tener consecuencias más allá de un sistema: afectar clientes, servicios esenciales, proveedores o continuidad de negocio. DORA establece un marco europeo de resiliencia operativa digital que exige abordar esos riesgos de forma organizada.

En este curso utilizaremos una API Java con Spring Boot, JDBC y PostgreSQL. Comprobaremos cómo los cambios de código, las pruebas, el análisis de calidad, las dependencias y los secretos forman parte de un mismo flujo de seguridad. En este primer módulo no modificaremos la aplicación: aprenderemos a formular riesgos y verificar qué demuestran los controles existentes.

## 2. Objetivos de aprendizaje

Al finalizar el módulo podrás:

- Explicar qué diferencia DevSecOps de DevOps y de la seguridad al final del desarrollo.
- Identificar la relación entre DORA y los controles técnicos del desarrollador.
- Distinguir responsabilidades de desarrollo, seguridad, operaciones y gobierno de riesgos.
- Relacionar los controles con las fases del ciclo de vida del software.
- Interpretar correctamente un resultado de Maven, JaCoCo y SonarQube.
- Elaborar una evidencia de seguridad vinculada a un cambio y decidir si un control requiere escalado.

## 3. Conceptos fundamentales

### 3.1. DevOps, DevSecOps y seguridad desde el diseño

DevOps fomenta la colaboración entre desarrollo y operaciones, y utiliza automatización para hacer las entregas repetibles. DevSecOps añade criterios de seguridad a esa colaboración. No crea una fase aislada ni convierte al programador en el único responsable de la seguridad.

Imagina una tarea que pide añadir una consulta de clientes. Un requisito puramente funcional diría «devolver los datos del cliente». Un requisito de seguridad también define quién puede consultar esos datos, qué campos se devuelven, cómo se impiden accesos indebidos y qué evidencia se conserva.

| Enfoque | Cuándo se comprueba la seguridad | Consecuencia |
|---|---|---|
| Seguridad al final | Antes de entregar | Descubrimientos tardíos y retrabajo |
| DevOps | Entrega automatizada | Puede automatizar errores si no hay controles |
| DevSecOps | Desde el diseño hasta operación | Prevención, detección y respuesta continua |

**Shift left:** anticipar controles al diseño y la programación, por ejemplo exigir una prueba de acceso no autorizado antes de integrar un cambio. **Shift right:** observar el sistema desplegado, gestionar alertas y vulnerabilidades que aparecen después de publicar. Ambas estrategias son complementarias.

```mermaid
flowchart LR
  A["Planificar y evaluar riesgos"] --> B["Codificar y revisar"]
  B --> C["Commit y comprobaciones"]
  C --> D["CI: tests y análisis"]
  D --> E["Aprobación y entrega"]
  E --> F["Monitorizar y responder"]
  F --> A
```

*Figura 1. Ciclo de vida con realimentación. El control de seguridad no termina al publicar.*

### 3.2. DORA: qué exige y qué significa para un desarrollador

DORA significa Digital Operational Resilience Act: Reglamento (UE) 2022/2554, aplicable desde el 17 de enero de 2025. No debe confundirse con las métricas DORA de rendimiento de entrega de software (DevOps Research and Assessment).

El reglamento se dirige a entidades financieras comprendidas en su ámbito y regula, entre otros aspectos, la gestión del riesgo TIC, incidentes, pruebas de resiliencia, riesgos de terceros e intercambio de información sobre ciberamenazas. La aplicación concreta depende de la entidad, su régimen y la proporcionalidad aplicable.

| Referencia normativa | Traducción orientativa a desarrollo | Evidencia posible |
|---|---|---|
| Arts. 5–6 | Responsabilidades y marco de riesgo TIC | Política, responsables y revisión |
| Art. 9 | Protección, prevención y cambios controlados | Ticket, PR, pruebas, aprobación |
| Arts. 10–11 | Detección, respuesta y recuperación | Alertas y resultados de pruebas de recuperación |
| Arts. 17–19 | Gestión y notificación de incidentes TIC | Registro y cronología, escalado interno |
| Arts. 24–25 | Pruebas de resiliencia | Informes, alcance y remediaciones |
| Art. 28 y ss. | Gestión de riesgos de terceros TIC | Inventario y evaluación de proveedores |

El Reglamento Delegado (UE) 2024/1774 detalla, en sus arts. 16 y 17, requisitos relativos al desarrollo/mantenimiento y a los cambios TIC para las entidades a las que corresponden esos artículos. Un cambio debe quedar bajo control: identificarlo, evaluarlo, probarlo, aprobarlo y verificarlo según las políticas aplicables.

**Importante:** ninguna de estas referencias prescribe que haya que usar SonarQube, JaCoCo o GitHub Actions. Son herramientas para implementar controles; una ejecución correcta no demuestra el cumplimiento integral de DORA. La clasificación y comunicación reglamentaria de incidentes corresponde a las funciones designadas por la entidad.

### 3.3. Papel del desarrollador: riesgos y responsabilidades

Un activo es algo que debe protegerse; una amenaza es una causa potencial de daño; una vulnerabilidad es una debilidad; el riesgo considera probabilidad e impacto en el contexto. Una lista de clientes es un activo. La consulta por una persona no autorizada es una amenaza. La ausencia de controles de acceso es una debilidad. Su riesgo depende del alcance de los datos, la exposición y las consecuencias.

| Rol | Responsabilidad típica |
|---|---|
| Desarrollo | Diseñar controles, corregir código, probar, documentar y escalar |
| Seguridad | Definir criterios, apoyar análisis de riesgos y validación |
| Operaciones | Configuración, despliegue, monitorización y recuperación |
| Responsable autorizado | Aprobar cambios y excepciones conforme a la política |
| Función de cumplimiento / gestión de incidentes | Evaluar obligaciones y coordinar las notificaciones que procedan |

Modelo simplificado del laboratorio:

```mermaid
flowchart LR
  U["Cliente HTTP local"] --> A["SecureBank API"]
  A --> J["Acceso JDBC"]
  J --> P[("PostgreSQL: datos ficticios")]
  G["Repositorio Git"] --> M["Maven y JaCoCo"]
  M --> S["SonarQube"]
```

*Figura 2. Componentes actuales del laboratorio. No se representa autenticación de usuario porque no está implementada en la API base.*

Preguntas de diseño: ¿quién puede consultar clientes?, ¿pueden introducirse datos inválidos?, ¿qué privilegios tiene la conexión JDBC?, ¿qué sucede si se filtra una credencial?, ¿qué pruebas demostrarían que el control funciona?

### 3.4. Controles durante el ciclo de vida

| Momento | Control | Herramienta/práctica que veremos |
|---|---|---|
| Diseño | Identificar activos, amenazas y requisitos | Modelado de amenazas y criterios de aceptación |
| Codificación | Validación, acceso seguro a datos, manejo de errores | Java y JDBC |
| Antes del commit | Detectar secretos y problemas rápidos | pre-commit, detect-secrets, TruffleHog |
| Integración | Tests, análisis estático, dependencias | Maven, JaCoCo, SonarQube, Dependency-Check |
| Entorno de pruebas | Evaluar comportamiento HTTP | OWASP ZAP |
| Operación | Detectar incidentes y recuperar | Alertas, procedimientos y registro |

- **SAST:** análisis estático de código sin ejecutar la aplicación.
- **SCA:** inventario y análisis de componentes/dependencias para detectar riesgos conocidos.
- **DAST:** pruebas sobre una aplicación en funcionamiento.
- **Secret scanning:** identifica posibles secretos en código, commits u otros artefactos.
- **JaCoCo:** mide cobertura del código durante tests; no es un escáner de vulnerabilidades.

No todos los controles están instalados o activados todavía. Los incorporaremos en módulos posteriores. SonarQube Community Build tiene capacidades de análisis de seguridad limitadas, especialmente para vulnerabilidades de inyección que requieren análisis avanzado. Complementaremos con revisión, pruebas y otras herramientas; un resultado sin hallazgos no descarta defectos de negocio.

### 3.5. Mitos frecuentes

| Mito | Realidad | Ejemplo |
|---|---|---|
| Si compila, es seguro | El compilador no verifica las políticas de negocio | Una consulta de clientes puede compilar y devolver datos indebidos |
| Si el Quality Gate pasa, no hay riesgos | Solo se han evaluado las condiciones configuradas | Una API sin autenticación puede tener un gate verde |
| La seguridad es tarea de otro equipo | El desarrollador implementa parte de los controles | Validar una entrada antes de ejecutar lógica |
| Un escáner caído equivale a cero hallazgos | No se ha realizado el control | Debe registrarse como error/no evaluado |
| Más cobertura equivale a más seguridad | Cobertura mide ejecución, no suficiencia de las aserciones | Un test puede ejecutar una línea sin comprobar permisos |

### 3.6. Evidencias y decisiones de cambio

Para que una comprobación sea trazable, registra qué cambio se evaluó, versión o commit, control, resultado, fecha, referencia de informe y decisión del responsable. Una captura sin contexto no basta para reconstruir el cambio. No incluyas tokens, contraseñas ni datos reales.

Distingue los estados **superado**, **fallido**, **no evaluado** y **no aplicable** (justificado). Si un control obligatorio falla o no se ejecuta, no declares el cambio seguro. Corrige o escala según la política. Una excepción requiere autorización, alcance, motivo, controles compensatorios y vencimiento.

## 4. Ejemplos guiados en SecureBank API

### Preparación

Abre el repositorio del curso en VS Code dentro del Dev Container. Ten disponible PostgreSQL. Trabaja en la raíz del repositorio. Usa únicamente tu proyecto SonarQube y datos ficticios. No necesitas instalar herramientas nuevas.

### Ejemplo 1. Una prueba funcional no es una prueba de autorización (4 minutos)

**Objetivo:** comprobar qué demuestra una petición HTTP y qué no demuestra.

**Paso 1.** Si la aplicación no está arrancada, ejecuta en una terminal:

```bash
mvn -f securebank-api/pom.xml spring-boot:run
```

**Paso 2.** En otra terminal, consulta la salud:

```bash
curl -i http://localhost:8080/api/health
```

Resultado esperado: HTTP 200 y respuesta de salud con estado UP. Esto evidencia disponibilidad básica de la API en ese instante, no recuperación ante una caída ni disponibilidad de producción.

**Paso 3.** Consulta los clientes ficticios:

```bash
curl -i http://localhost:8080/api/customers
```

Resultado esperado: HTTP 200 y un JSON con registros ficticios. La base no implementa autenticación. Que funcione sin credenciales es deliberado en este laboratorio y sería un requisito de seguridad pendiente si la API se destinara a datos reales.

**Paso 4.** Ejecuta una búsqueda válida con codificación URL:

```bash
curl -i --get \
  --data-urlencode "name=Ana Demo" \
  http://localhost:8080/api/customers/search
```

Resultado esperado: HTTP 200 y coincidencias conforme a los datos iniciales. La prueba no demuestra por sí sola que todas las entradas estén protegidas.

**Pregunta:** ¿podemos autorizar la publicación de esta API con datos financieros reales basándonos solo en estas respuestas? No. Faltan, como mínimo, requisitos y pruebas de identidad, autorización y tratamiento de datos.

#### Revisión guiada del código (sin modificarlo)

En `securebank-api/src/main/java/com/datiacode/securebank/` abre:

- **BankController.java:** método `customers()`. El endpoint llama directamente al repositorio, sin comprobar identidad ni permisos. El 200 sin credenciales demuestra que la consulta local no exige autenticación; en una aplicación financiera con datos protegidos sería un control pendiente.
- **BankRepository.java:** método `customers()` y record `Customer`. La consulta selecciona explícitamente id, name y email, no internal_note; el record limita la respuesta a esos tres campos. Minimización de datos no equivale a autorización. El método `search(String name)` usa `WHERE name = ?` y pasa name como parámetro de JdbcTemplate: es una buena práctica de acceso a datos, que profundizaremos en el módulo 3.
- **BankControllerTest.java** (en `securebank-api/src/test/java/com/datiacode/securebank/`): método `customersDoNotExposeInternalNote()`. Es una prueba automatizada con objetivo de seguridad: verifica que la respuesta del controlador no incluye ese campo en el escenario simulado. No demuestra por sí sola el comportamiento real del repositorio ni comprueba autorización.

Si dispones de jq, puedes comprobar adicionalmente la respuesta HTTP observada:

```bash
curl -fsS http://localhost:8080/api/customers | jq .
curl -fsS http://localhost:8080/api/customers | jq -e 'type == "array" and length > 0 and all(.[]; (keys | sort) == ["email","id","name"])'
```

La segunda comprobación espera true y salida 0: hay registros y cada objeto contiene exactamente las tres claves previstas. Sin jq, inspecciona el JSON de la petición original. No instalar herramientas durante esta demostración.

#### Relación entre la teoría y la práctica

| Concepto del módulo 1 | Aplicación en el ejemplo |
|---|---|
| Seguridad desde el diseño y shift left (§3.1) | Definir desde el diseño quién puede consultar los clientes y qué campos puede recibir. |
| Riesgos y responsabilidades (§3.3) | Activo: datos de clientes; amenaza: consulta indebida; debilidad: ausencia de control de acceso; impacto posible: pérdida de confidencialidad. |
| Controles durante el ciclo de vida (§3.4) | Revisar código y ejecutar pruebas de seguridad antes de integrar cambios. |
| Mitos y evidencias (§3.5–3.6) | HTTP 200 y un test verde prueban condiciones concretas, no seguridad integral. Registrar petición, respuesta y revisión. |
| DORA (§3.2, art. 9) | Ilustrar protección y prevención del riesgo TIC, sin afirmar cumplimiento por una prueba aislada. |

**Conexión con el módulo 2:** §2, fundamentos y §8, autorización, sesiones y datos sensibles. OWASP A01 (control de acceso) y A07 (autenticación): en la aplicación independiente del módulo 2 se escribirán/activarán pruebas negativas y se corregirá la autorización por recurso y la exposición de datos. La identidad se simulará con MockMvc; no se implementará un login real. La consulta parametrizada se desarrolla en el módulo 3.

**Conclusión:** hay minimización de datos y parametrización de la búsqueda, pero no autenticación ni autorización de usuarios. Identificamos estos controles y carencias; no corregimos código en este módulo.

### Ejemplo 2. Identificar un control de validación (4 minutos)

**Objetivo:** distinguir una prueba positiva de una negativa.

**Paso 1.** Registra el recuento inicial de clientes (consulta PostgreSQL indicada en la revisión guiada de este ejemplo). Envía una solicitud con un nombre vacío y correo inválido:

```bash
curl -i -X POST http://localhost:8080/api/customers \
  -H 'Content-Type: application/json' \
  -d '{"name":"","email":"incorrecto"}'
```

Resultado esperado: HTTP 400. La petición no debe crear un cliente. Si obtienes otro código, registra la diferencia y revisa el estado de la API, sin declarar el control superado.

**Paso 2.** Consulta de nuevo el listado para observar que los registros iniciales siguen presentes. Si necesitas demostrar ausencia de efectos laterales de forma rigurosa, añade una prueba automatizada que compare el estado antes y después; se trabajará en módulos posteriores.

**Paso 3.** Formula el criterio de aceptación: «Dado un nombre vacío y un correo inválido, cuando se solicita el alta, entonces la aplicación rechaza la petición con 400 y no persiste un nuevo cliente».

El 400 prueba rechazo de esa entrada específica, no cobertura total de la validación ni ausencia de otras vulnerabilidades. No se ejecutan ataques sobre sistemas externos.

#### Revisión guiada del código y evidencia

Antes de repetir la petición inválida, registra el número de clientes; después, vuelve a consultarlo (sin otros procesos escribiendo en la BD):

```bash
PGPASSWORD="$DB_PASSWORD" psql -h db -U "$DB_USER" -d securebank -c 'SELECT count(*) FROM customers;'
```

Opcionalmente, con jq: `curl -fsS http://localhost:8080/api/customers | jq 'length'`. En la base inicial hay tres clientes; si el entorno ya contiene más, compara el recuento inicial y final, no un valor fijo. Un recuento idéntico es una evidencia básica de que no se añadió un registro en esta prueba, no una prueba exhaustiva de ausencia de efectos laterales.

Abre `BankController.java` y muestra `create(@Valid @RequestBody NewCustomer input)` y el record `NewCustomer`: @NotBlank rechaza nulos, vacío y espacios; @Size limita longitud; @Email comprueba formato, no existencia del buzón. @Valid activa las restricciones antes de ejecutar el método. @RequestBody deserializa, no constituye una protección por sí solo.

En `BankControllerTest.java`, muestra `invalidCustomerIsRejected()`: MockMvc espera 400 y Mockito verifica `verifyNoInteractions(repository)`. Esta prueba demuestra que, para la entrada probada y con repositorio simulado, no se invoca la persistencia. Complementa la comprobación HTTP/BD. No implica que todas las entradas estén protegidas.

Revisa también `securebank-api/src/main/resources/application.properties`: `server.error.include-message=never` y `server.error.include-stacktrace=never`. En el 400 observado se devuelve un error genérico, sin traza ni detalles de clases. Estas propiedades no protegen cuerpos de error construidos explícitamente por el controlador.

#### Relación entre la teoría y la práctica

| Concepto del módulo 1 | Aplicación en el ejemplo |
|---|---|
| Seguridad desde el diseño y shift left (§3.1) | Definir restricciones del DTO y verificar entradas inválidas durante el desarrollo. |
| Riesgo y responsabilidad (§3.3) | Proteger integridad de datos; el desarrollador implementa y prueba los criterios de aceptación. |
| Controles en el ciclo de vida (§3.4) | Validación en servidor y test negativo repetible en Maven/CI. |
| Evidencias (§3.6) | HTTP 400, recuento antes/después, test MockMvc y ausencia de interacción con repositorio. Registrar resultados reales. |
| DORA (§3.2, art. 9) | Ejemplo de prevención y protección de la integridad de la información; no acredita cumplimiento global. |

**Conexión con el módulo 2:** §6, validación de entradas y §7, excepciones y registros. Allí se parte de un DTO sin restricciones y se añade @Valid y restricciones de Jakarta Validation tras reproducir el fallo con pruebas negativas. También se corrigen respuestas que revelan información interna. La gestión segura de errores se relaciona con OWASP A10; un 400 aislado no demuestra que esa categoría esté cubierta.

**Conclusión:** se comprueba un control existente de validación y un tratamiento genérico del error observado. Validar datos no equivale a autorizar a quien solicita el alta. No modificamos código en este módulo.

### Ejemplo 3. Leer un Quality Gate y relacionarlo con el cambio (5 minutos)

**Objetivo:** aprender a interpretar una evidencia de análisis estático y cobertura.

**Paso 1.** Identifica el código y comprueba cambios locales:

```bash
git rev-parse --short HEAD
git status --short
```

Si hay cambios sin commit, anótalos: el SHA no identifica por sí solo todos los archivos analizados.

**Paso 2.** Observa en el proyecto SonarQube asignado el informe más reciente. Si ya hay un análisis, no es necesario repetirlo durante estos 30 minutos. En caso contrario, el instructor puede utilizar su análisis de demostración. Para generar tu informe posteriormente:

```bash
bash scripts/run-sonar.sh
```

Introduce clave, nombre y token de análisis asignados. No utilices contraseña web ni token administrativo. La primera ejecución puede tardar por la descarga de dependencias.

**Paso 3.** Revisa Summary → Overall Code y New Code. Como referencia, el análisis piloto del 7 de diciembre de 2026 mostró:

| Indicador | Resultado del piloto |
|---|---|
| Quality Gate | Passed |
| Cobertura global | 36,4 % |
| Seguridad, fiabilidad y mantenibilidad | A, 0 incidencias abiertas |
| Duplicación | 0,0 % |
| Security Hotspots | 0 |

Los valores de tu proyecto pueden diferir. El 36,4 % no representa el porcentaje de seguridad. Un gate aprobado y cero hallazgos no excluyen vulnerabilidades. La advertencia Limited security analysis de Community Build es relevante. El gate puede centrarse en código nuevo; la cobertura global baja no contradice automáticamente su aprobación.

**Paso 4.** En caso de haber generado un análisis local, verifica el informe JaCoCo:

```bash
ls -lh securebank-api/target/site/jacoco/jacoco.xml
```

El HTML se encuentra en securebank-api/target/site/jacoco/index.html. La existencia del XML prueba que se generó, no que SonarQube lo importó: contrasta con Overall Code. BUILD SUCCESS tampoco significa por sí solo Quality Gate Passed.

**Paso 5.** Registra el resultado real y el alcance en la ficha del siguiente apartado. Si utilizaste un informe anterior, no lo vincules a tu HEAD sin verificar su correspondencia.

#### Relación entre la teoría y la práctica

| Concepto del módulo 1 | Aplicación en el ejemplo |
|---|---|
| Shift left y automatización (§3.1 y §3.4) | Ejecutar tests y análisis estático antes de entregar el cambio; generar cobertura de forma repetible. |
| Mitos frecuentes (§3.5) | BUILD SUCCESS, Quality Gate Passed y cobertura no certifican ausencia de vulnerabilidades. |
| Evidencias y decisiones (§3.6) | Vincular el análisis a la versión realmente evaluada, fecha, perfil, gate y resultados. Registrar los controles no evaluados. |
| DORA (§3.2, art. 9 y gestión de cambios TIC) | Ilustrar evidencias de prueba y revisión para una decisión de cambio; el gate no sustituye la aprobación ni la evaluación de riesgos. |

**Conexión con el módulo 2:** §5, SonarQube y análisis inicial y §9, verificación y segundo análisis. Allí se revisarán Issues, Security Hotspots, Quality Profile y Quality Gate, y se compararán resultados de la misma aplicación antes y después de corregirla. SonarQube Community Build no garantiza detectar fallos de autorización de negocio; se complementa con pruebas y revisión.

**Conclusión:** un Quality Gate verde es evidencia de condiciones concretas, no una decisión automática de seguridad ni certificación de DORA.

## 5. Caso práctico individual: revisión de un cambio (5 minutos)

La entidad ficticia quiere publicar una nueva búsqueda de clientes. Las pruebas funcionales pasan y el Quality Gate está verde. El equipo no ha definido quién puede consultar cada cliente ni ha ejecutado una prueba de autorización.

Rellena la [ficha de evaluación](ejemplos/ficha-evidencia.md) con:

1. Activo, amenaza, vulnerabilidad o control pendiente e impacto posible.
2. Dos criterios de aceptación de seguridad y una prueba negativa.
3. Controles que aplicarías en diseño, código, CI y operación.
4. Una evidencia concreta vinculada al cambio.
5. Decisión: aprobar, corregir antes de aprobar o escalar, explicando por qué.

**Entrega esperada:** una ficha breve y argumentada, sin modificar código. El ejercicio se discute con el instructor. No asumas controles que no se han probado.

Variación para estudio autónomo: una dependencia presenta una vulnerabilidad conocida después de desplegar. ¿Qué controles de detección y respuesta aplicarías y quién debe aceptar una eventual excepción?

## 6. Otros casos de uso

| Contexto | Problema | Control y resultado esperado |
|---|---|---|
| Cambio urgente de aplicación | Se omite la revisión | Ticket, evaluación y aprobación según política; trazabilidad |
| Dependencia vulnerable tras publicar | El riesgo cambia sin nuevo commit | Escaneo periódico y actualización verificada; reducción de exposición |
| Escáner no disponible | El informe no existe | Registrar no evaluado, resolver o escalar; evitar una aprobación ficticia |
| Incidente de datos | Acceso indebido sospechado | Escalar, preservar evidencias sin datos sensibles y seguir el procedimiento interno |

## 7. Errores comunes y recomendaciones

No confundas el resultado de una herramienta con el estado del riesgo. Evita las pruebas que solo verifican el camino feliz. Identifica quién es responsable de una decisión, registra qué se comprobó y evita guardar información sensible en los informes. Utiliza controles rápidos en el desarrollo y controles más completos donde corresponda. Nunca publiques una aplicación deliberadamente incompleta como si estuviese preparada para producción.

## 8. Resumen

DevSecOps integra la seguridad desde el diseño hasta la operación. DORA aporta el marco de resiliencia y riesgo TIC; las herramientas son medios para aplicar controles, no certificados de conformidad. El desarrollador convierte requisitos en código y pruebas, conserva evidencias y escala los riesgos. En el módulo siguiente pasaremos de interpretar controles a analizar y refactorizar código Java.

## 9. Glosario

| Término | Definición y ejemplo |
|---|---|
| SDLC | Ciclo de vida del software; diseño a retirada |
| DevSecOps | Seguridad integrada en desarrollo y operación |
| DORA | Reglamento europeo de resiliencia digital financiera |
| TIC | Tecnologías de información y comunicación |
| Shift left | Adelantar controles; revisión de diseño |
| Shift right | Control tras despliegue; alertas |
| SAST | Análisis estático; revisión automatizada de código |
| SCA | Análisis de componentes; bibliotecas vulnerables |
| DAST | Prueba dinámica; peticiones HTTP en entorno autorizado |
| Cobertura | Parte del código ejecutada por pruebas |
| Quality Gate | Resultado de condiciones configuradas de calidad |
| Evidencia | Resultado verificable y trazable a un cambio |
| Mínimo privilegio | Conceder solo los permisos necesarios |
| Excepción | Aceptación temporal autorizada de una desviación |

## 10. Autoevaluación (ampliación fuera de aula)

1. ¿Qué distingue DevSecOps? A) Seguridad en todo el ciclo. B) Eliminar tests. C) Firewall únicamente. D) Solo producción.
2. ¿Qué regula DORA? A) Sintaxis Java. B) Resiliencia operativa digital financiera. C) Licencias Git. D) Formato de commits.
3. ¿Qué significa shift left? A) Desplegar sin pruebas. B) Ignorar alertas. C) Adelantar controles. D) Revisar únicamente producción.
4. ¿Qué es SCA? A) Pruebas de interfaz. B) Autenticación. C) Medición de cobertura. D) Análisis de componentes.
5. ¿Qué demuestra un gate verde? A) Que las condiciones evaluadas se superaron. B) Seguridad absoluta. C) Cumplimiento integral de DORA. D) Ausencia futura de incidentes.
6. ¿Quién acepta una excepción? A) Cualquier programador. B) Responsable autorizado. C) Maven. D) Usuario anónimo.
7. ¿Qué demuestra HTTP 400 en el ejemplo? A) Seguridad completa. B) Ausencia de incidentes. C) Rechazo de esa entrada. D) Autorización correcta.
8. ¿Qué identifica una evidencia reproducible? A) Solo color. B) Password. C) Nombre del alumno únicamente. D) Cambio, control y resultado.
9. ¿Qué hacer si no funciona un scanner obligatorio? A) Registrar no evaluado y resolver/escalar. B) Aprobar. C) Ocultarlo. D) Dar permisos de administrador.
10. ¿Qué diferencia riesgo de vulnerabilidad? A) Nada. B) El riesgo considera probabilidad e impacto en contexto. C) Riesgo es un token. D) Toda debilidad es un incidente.

Las respuestas razonadas se revisarán con el instructor.

## 11. Referencias y recursos

- [Reglamento (UE) 2022/2554 — DORA](https://eur-lex.europa.eu/eli/reg/2022/2554/oj?locale=es).
- [Reglamento Delegado (UE) 2024/1774](https://eur-lex.europa.eu/legal-content/EN/ALL/?uri=CELEX%3A32024R1774), arts. 16–17.
- [Comisión Europea: actos de desarrollo de DORA](https://finance.ec.europa.eu/regulation-and-supervision/financial-services-legislation/implementing-and-delegated-acts/digital-operational-resilience-regulation_en).
- [OWASP Developer Guide](https://devguide.owasp.org/).
- [NIST Secure Software Development Framework](https://csrc.nist.gov/Projects/ssdf).
- [Documentación SonarQube Community Build](https://docs.sonarsource.com/sonarqube-community-build/).
- [JaCoCo Maven Plugin](https://www.jacoco.org/jacoco/trunk/doc/maven.html).

## 12. Recursos visuales para repasar

Los dos diagramas Mermaid de este manual se pueden visualizar en un visor compatible. Como ampliación gráfica se propone una infografía del ciclo DevSecOps y una matriz riesgo → control → evidencia. Son propuestas, no imágenes externas incluidas.

