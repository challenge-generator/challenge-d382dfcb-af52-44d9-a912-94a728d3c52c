# Aplicación de principios KISS y YAGNI en la codificación

El sistema de gestión de préstamos de un banco requiere una nueva funcionalidad para calcular el interés de los préstamos basándose en diferentes tipos de tasas. Los préstamos pueden ser de tasa fija o variable. La tasa fija se aplica directamente al monto del préstamo, mientras que la tasa variable se calcula en función de un índice de referencia. El sistema debe aplicar los principios KISS y YAGNI para evitar sobreingeniería y mantener el código limpio y mantenible.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Codificación pragmática |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Implementación inicial de la funcionalidad

**Objetivo:** Crear una funcionalidad básica para calcular el interés de los préstamos.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Implementa una función que calcule el interés de un préstamo de tasa fija.
- Aplica el principio KISS para mantener el código simple y directo.

**Entregable:** Función que calcula el interés de un préstamo de tasa fija.

<details>
<summary>Pistas de conocimiento</summary>

- Revisa los conceptos de KISS y YAGNI antes de comenzar.
- Mantén el código limpio y evita sobreingeniería.

</details>

### Fase 2: Extensión para tasas variables

**Objetivo:** Ampliar la funcionalidad para calcular el interés de los préstamos de tasa variable.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa una función que calcule el interés de un préstamo de tasa variable en función de un índice de referencia.
- Aplica el principio YAGNI para evitar agregar funcionalidades innecesarias.

**Entregable:** Función que calcula el interés de un préstamo de tasa variable.

<details>
<summary>Pistas de conocimiento</summary>

- Revisa los conceptos de KISS y YAGNI antes de comenzar.
- Mantén el código limpio y evita sobreingeniería.

</details>

### Fase 3: Refactorización y optimización

**Objetivo:** Refactorizar y optimizar el código para mejorar su mantenibilidad y rendimiento.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Refactorizar la pieza `LoanCalculator` para eliminar duplicación y mejorar legibilidad.
- Asegurar que las pruebas de aceptación de las fases f1 y f2 sigan pasando tras la refactorización.
- Optimizar el manejo de errores en `LoanErrorMapper` para centralizar la lógica de mapeo.

**Entregable:** Código refactorizado y optimizado que calcula el interés de los préstamos, con pruebas de aceptación que validan el comportamiento antes y después de la refactorización.

<details>
<summary>Pistas de conocimiento</summary>

- Revisa los conceptos de KISS y YAGNI antes de comenzar.
- Mantén el código limpio y evita sobreingeniería.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son los principios KISS y YAGNI y cómo se aplican en la codificación?
- **paraQueSirve**: ¿Para qué sirven los principios KISS y YAGNI en el desarrollo de software?
- **comoSeUsa**: ¿Cómo se aplican los principios KISS y YAGNI en la implementación de la funcionalidad de cálculo de intereses?
- **erroresComunes**: ¿Cuáles son los errores comunes al aplicar los principios KISS y YAGNI?
- **queDecisionesImplica**: ¿Qué decisiones implica la aplicación de los principios KISS y YAGNI en la refactorización y optimización del código?

## Criterios de Evaluacion

- Implementación correcta de la funcionalidad de cálculo de intereses de tasa fija.
- Implementación correcta de la funcionalidad de cálculo de intereses de tasa variable.
- Refactorización y optimización del código siguiendo los principios KISS y YAGNI.
- Aplicación adecuada de los principios KISS y YAGNI en todo el proceso.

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

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Debes repasar los conceptos de Kiss y Yagni | chequeo estatico (code): exige `YAGNI`, `KISS` | Restriccion no verificada en chequeo estatico (code): exige `YAGNI`, `KISS` |

## Herramientas

- **KISS**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Clean Code**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **YAGNI**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
