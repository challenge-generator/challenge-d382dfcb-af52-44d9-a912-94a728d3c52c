# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Aplicación de principios KISS y YAGNI en la codificación**.

| | |
|---|---|
| Tema | Codificación pragmática |
| Nivel | advanced-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | capas estándar |
| Tiempo estimado | 8 horas |

## Herramientas

- **KISS**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Clean Code**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **YAGNI**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- org.projectlombok:lombok
- org.springframework.boot:spring-boot-starter-validation

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Implementación inicial de la funcionalidad**: Función que calcula el interés de un préstamo de tasa fija.
- **Fase 2 — Extensión para tasas variables**: Función que calcula el interés de un préstamo de tasa variable.
- **Fase 3 — Refactorización y optimización**: Código refactorizado y optimizado que calcula el interés de los préstamos, con pruebas de aceptación que validan el comportamiento antes y después de la refactorización.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/com/example/reto/infrastructure/inbound/LoanController.java` — La pieza p2 (Exposición de la funcionalidad de cálculo de interés vía API REST, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/com/example/reto/infrastructure/outbound/LoanErrorMapper.java` — La pieza p6 (Centralización del mapeo de errores para respuestas HTTP, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/com/example/reto/domain/LoanCalculator.java` — absorbida: fuga de la pieza p2

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación inicial de la funcionalidad | Cálculo de interés para préstamos de tasa fija | — | La función calcula el interés de un préstamo de tasa fija correctamente.; La función maneja casos de error como montos negativos o tasas inválidas. | — | — |
| f1 — Implementación inicial de la funcionalidad | Exposición de la funcionalidad de cálculo de interés vía API REST | `src/main/java/com/example/reto/infrastructure/inbound/LoanController.java:LoanController` | La función calcula el interés de un préstamo de tasa fija correctamente.; La función maneja casos de error como montos negativos o tasas inválidas. | — | — |
| f2 — Extensión para tasas variables | Extensión del cálculo de interés para tasas variables | — | La función calcula el interés de un préstamo de tasa variable correctamente.; La función maneja casos de error como tasas variables inválidas o plazos inconsistentes. | — | — |
| f2 — Extensión para tasas variables | Exposición de la funcionalidad de cálculo de interés de tasa variable vía API REST | `src/main/java/com/example/reto/infrastructure/inbound/LoanController.java:LoanController` | La función calcula el interés de un préstamo de tasa variable correctamente.; La función maneja casos de error como tasas variables inválidas o plazos inconsistentes. | — | — |
| f3 — Refactorización y optimización | Refactorización para unificar lógica de cálculo de interés | — | El código refactorizado mantiene la misma funcionalidad que antes de la refactorización.; Las pruebas de aceptación de las fases f1 y f2 pasan sin modificaciones. | — | — |
| f3 — Refactorización y optimización | Centralización del mapeo de errores para respuestas HTTP | `src/main/java/com/example/reto/infrastructure/outbound/LoanErrorMapper.java:LoanErrorMapper` | El código refactorizado mantiene la misma funcionalidad que antes de la refactorización.; Las pruebas de aceptación de las fases f1 y f2 pasan sin modificaciones. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Debes repasar los conceptos de Kiss y Yagni | chequeo estatico (code): exige `YAGNI`, `KISS` | Restriccion no verificada en chequeo estatico (code): exige `YAGNI`, `KISS` |

## Lo que falta y tenes que completar

No se detectaron huecos: estan los archivos declarados, el boilerplate del stack y ninguna referencia quedo colgando. Igual corre el comando de verificacion — que los archivos existan no garantiza que compilen.

### Presentes (10)

- `src/main/java/Application.java`
- `pom.xml`
- `src/main/java/com/example/reto/domain/LoanCalculator.java`
- `src/main/java/com/example/reto/domain/LoanValidationException.java`
- `src/main/java/com/example/reto/domain/InterestResponse.java`
- `src/main/java/com/example/reto/domain/ErrorResponse.java`
- `src/main/java/com/example/reto/infrastructure/inbound/LoanController.java`
- `src/main/java/com/example/reto/infrastructure/outbound/LoanErrorMapper.java`
- `src/main/resources/application.yml`
- `src/test/java/com/example/reto/domain/LoanCalculatorTest.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/bank/loan/domain` (ausente)
- `src/main/java/com/bank/loan/application` (ausente)
- `src/main/java/com/bank/loan/infrastructure/inbound` (ausente)
- `src/main/java/com/bank/loan/infrastructure/outbound` (ausente)
- `src/main/resources` (presente)
- `src/test/java/com/bank/loan` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **capas estándar**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2
- Brecha que el reto ataca: APLICA filosofías YAGNI y KISS para crear soluciones explícitas mapeadeas por necesidades de negocio evitando la sobreingeniería.

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
