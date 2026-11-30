# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/com/example/reto/infrastructure/inbound/LoanController.java` — La pieza p2 (Exposición de la funcionalidad de cálculo de interés vía API REST, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/com/example/reto/infrastructure/outbound/LoanErrorMapper.java` — La pieza p6 (Centralización del mapeo de errores para respuestas HTTP, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/com/example/reto/domain/LoanCalculator.java` — absorbida: fuga de la pieza p2

## Herramientas

- **KISS**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Clean Code**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **YAGNI**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2

### Brecha de conocimiento
APLICA filosofías YAGNI y KISS para crear soluciones explícitas mapeadeas por necesidades de negocio evitando la sobreingeniería.

### Reto
- Tema: Codificación pragmática
- Seniority: advanced-l2
- Tipo: practical
- Título: Aplicación de principios KISS y YAGNI en la codificación
- Tiempo estimado: 8 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Implementación inicial de la funcionalidad — objetivo: Crear una funcionalidad básica para calcular el interés de los préstamos. — entregable (NO resolver): Función que calcula el interés de un préstamo de tasa fija.
- Fase 2: Extensión para tasas variables — objetivo: Ampliar la funcionalidad para calcular el interés de los préstamos de tasa variable. — entregable (NO resolver): Función que calcula el interés de un préstamo de tasa variable.
- Fase 3: Refactorización y optimización — objetivo: Refactorizar y optimizar el código para mejorar su mantenibilidad y rendimiento. — entregable (NO resolver): Código refactorizado y optimizado que calcula el interés de los préstamos, con pruebas de aceptación que validan el comportamiento antes y después de la refactorización.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: src/main/java/Application.java ===
package com.example.reto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// KISS: Keep It Simple, Small - esta clase solo inicia la aplicación
// YAGNI: You Aren't Gonna Need It - sin funcionalidades extra innecesarias
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/com/example/reto/domain/LoanCalculator.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

@Service
public class LoanCalculator {

    private static final BigDecimal MAX_LOAN_AMOUNT = new BigDecimal("1000000");
    private static final BigDecimal MIN_LOAN_AMOUNT = new BigDecimal("1000");
    private static final int MAX_TERM_MONTHS = 360;
    private static final int MIN_TERM_MONTHS = 1;

    public InterestResponse calculateInterest(BigDecimal amount, int termMonths, BigDecimal rate, boolean isFixedRate)
            throws LoanValidationException {
              throw new UnsupportedOperationException("TODO(reto): calculateInterest");
            }

    private void validateLoanParameters(BigDecimal amount, int termMonths, BigDecimal rate)
            throws LoanValidationException {
        if (amount == null || amount.compareTo(MIN_LOAN_AMOUNT) < 0 || amount.compareTo(MAX_LOAN_AMOUNT) > 0) {
            throw new LoanValidationException("El monto del préstamo debe estar entre " +
                    MIN_LOAN_AMOUNT + " y " + MAX_LOAN_AMOUNT);
        }
        if (termMonths < MIN_TERM_MONTHS || termMonths > MAX_TERM_MONTHS) {
            throw new LoanValidationException("El plazo debe estar entre " +
                    MIN_TERM_MONTHS + " y " + MAX_TERM_MONTHS + " meses");
        }
        if (rate == null) {
            throw new LoanValidationException("La tasa de interés no puede ser nula");
        }
    }

    private BigDecimal calculateFixedInterest(BigDecimal amount, int termMonths, BigDecimal rate) {
      throw new UnsupportedOperationException("TODO(reto): calculateFixedInterest");
    }

    private BigDecimal calculateVariableInterest(BigDecimal amount, int termMonths, BigDecimal referenceRate) {
      throw new UnsupportedOperationException("TODO(reto): calculateVariableInterest");
    }
}

// === ARCHIVO: src/main/java/com/example/reto/domain/LoanValidationException.java ===
package com.example.reto.domain;

import java.math.BigDecimal;

public class LoanValidationException extends Exception {
    private final String errorCode;
    private final BigDecimal invalidValue;
    private final String parameterName;

    public LoanValidationException(String message) {
        super(message);
        this.errorCode = "VALIDATION_ERROR";
        this.invalidValue = null;
        this.parameterName = null;
    }

    public LoanValidationException(String message, String parameterName, BigDecimal invalidValue) {
        super(message);
        this.errorCode = "INVALID_PARAMETER";
        this.parameterName = parameterName;
        this.invalidValue = invalidValue;
    }

    public LoanValidationException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "INTERNAL_ERROR";
        this.invalidValue = null;
        this.parameterName = null;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public BigDecimal getInvalidValue() {
        return invalidValue;
    }

    public String getParameterName() {
        return parameterName;
    }

    public ErrorResponse toErrorResponse() {
        return new ErrorResponse(
                errorCode,
                getMessage(),
                parameterName != null ? parameterName : "",
                invalidValue != null ? invalidValue.toString() : ""
        );
    }
}

// === ARCHIVO: src/main/java/com/example/reto/domain/InterestResponse.java ===
package com.example.reto.domain;

import java.math.BigDecimal;

public record InterestResponse(
        BigDecimal loanAmount,
        int termMonths,
        BigDecimal rate,
        boolean isFixedRate,
        BigDecimal interest,
        BigDecimal totalAmount) {

    public InterestResponse {
        if (loanAmount == null || loanAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto del préstamo debe ser positivo");
        }
        if (termMonths <= 0) {
            throw new IllegalArgumentException("El plazo debe ser positivo");
        }
        if (rate == null || rate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("La tasa debe ser positiva");
        }
        if (interest == null || interest.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El interés no puede ser negativo");
        }
        if (totalAmount == null || totalAmount.compareTo(loanAmount) < 0) {
            throw new IllegalArgumentException("El monto total debe ser mayor o igual al préstamo");
        }
    }
}

// === ARCHIVO: src/main/java/com/example/reto/domain/ErrorResponse.java ===
package com.example.reto.domain;

public record ErrorResponse(
        String errorCode,
        String message,
        String parameterName,
        String invalidValue) {

    public ErrorResponse {
        if (errorCode == null || errorCode.isBlank()) {
            throw new IllegalArgumentException("El código de error es obligatorio");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("El mensaje de error es obligatorio");
        }
    }
}

// === ARCHIVO: src/main/java/com/example/reto/infrastructure/inbound/LoanController.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.infrastructure.inbound;


import com.example.reto.infrastructure.outbound.LoanErrorMapper;
import com.example.reto.domain.InterestResponse;
import com.example.reto.domain.LoanCalculator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
public class LoanController {

    private final LoanCalculator loanCalculator;
    private final LoanErrorMapper errorMapper;

    public LoanController(LoanCalculator loanCalculator, LoanErrorMapper errorMapper) {
        this.loanCalculator = loanCalculator;
        this.errorMapper = errorMapper;
    }

    @GetMapping("/interest/fixed")
    public ResponseEntity<InterestResponse> calculateFixedRateInterest(
            @RequestParam BigDecimal principal,
            @RequestParam BigDecimal rate,
            @RequestParam int term) {
              throw new UnsupportedOperationException("TODO(reto): GetMapping");
            }

    @GetMapping("/interest/variable")
    public ResponseEntity<InterestResponse> calculateVariableRateInterest(
            @RequestParam BigDecimal principal,
            @RequestParam List<BigDecimal> rates,
            @RequestParam int term) {
              throw new UnsupportedOperationException("TODO(reto): GetMapping");
            }
}

// === ARCHIVO: src/main/java/com/example/reto/infrastructure/outbound/LoanErrorMapper.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.infrastructure.outbound;

import com.example.reto.domain.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class LoanErrorMapper {

    public static ResponseEntity<ErrorResponse> mapException(Exception ex) {
      throw new UnsupportedOperationException("TODO(reto): mapException");
    }
}

// === ARCHIVO: src/main/resources/application.yml ===
server:
  port: 8080

spring:
  application:
    name: reto
  main:
    banner-mode: off

logging:
  level:
    root: INFO
    com.example.reto: DEBUG
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"

loan:
  validation:
    min-amount: 1000
    max-amount: 1000000
    min-term-months: 1
    max-term-months: 360
    default-spread: 2
  calculation:
    precision: 2
    rounding-mode: HALF_UP

management:
  endpoints:
    web:
      exposure:
        include: health,info
  endpoint:
    health:
      show-details: always

// === ARCHIVO: src/test/java/com/example/reto/domain/LoanCalculatorTest.java ===
package com.example.reto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("LoanCalculator - Pruebas unitarias del cálculo de intereses")
class LoanCalculatorTest {

    private final LoanCalculator calculator = new LoanCalculator();

    @Nested
    @DisplayName("Casos de éxito - Tasa Fija")
    class FixedRateSuccessCases {

        @Test
        @DisplayName("Debe calcular interés correctamente para tasa fija básica")
        void calculateFixedInterest_basicCase() throws LoanValidationException {
            BigDecimal principal = new BigDecimal("10000");
            BigDecimal rate = new BigDecimal("12");
            int term = 12;

            InterestResponse response = calculator.calculateInterest(principal, term, rate, true);

            assertNotNull(response);
            assertEquals(principal, response.loanAmount());
            assertEquals(term, response.termMonths());
            assertEquals(rate, response.rate());
            assertTrue(response.isFixedRate());
            assertNotNull(response.interest());
            assertTrue(response.interest().compareTo(BigDecimal.ZERO) > 0);
            assertEquals(response.loanAmount().add(response.interest()), response.totalAmount());
        }

        @Test
        @DisplayName("Debe calcular interés para monto mayor a un año")
        void calculateFixedInterest_longTerm() throws LoanValidationException {
            BigDecimal principal = new BigDecimal("50000");
            BigDecimal rate = new BigDecimal("10");
            int term = 36;

            InterestResponse response = calculator.calculateInterest(principal, term, rate, true);

            assertNotNull(response);
            BigDecimal expectedInterest = new BigDecimal("15000.00");
            assertEquals(0, response.interest().compareTo(expectedInterest));
        }

        @Test
        @DisplayName("Debe calcular interés con tasa baja")
        void calculateFixedInterest_lowRate() throws LoanValidationException {
            BigDecimal principal = new BigDecimal("100000");
            BigDecimal rate = new BigDecimal("5");
            int term = 24;

            InterestResponse response = calculator.calculateInterest(principal, term, rate, true);

            assertNotNull(response);
            BigDecimal expectedInterest = new BigDecimal("10000.00");
            assertEquals(0, response.interest().compareTo(expectedInterest));
        }
    }

    @Nested
    @DisplayName("Casos de éxito - Tasa Variable")
    class VariableRateSuccessCases {

        @Test
        @DisplayName("Debe calcular interés correctamente para tasa variable")
        void calculateVariableInterest_basicCase() throws LoanValidationException {
            BigDecimal principal = new BigDecimal("20000");
            BigDecimal referenceRate = new BigDecimal("8");
            int term = 24;

            InterestResponse response = calculator.calculateInterest(principal, term, referenceRate, false);

            assertNotNull(response);
            assertEquals(principal, response.loanAmount());
            assertEquals(term, response.termMonths());
            assertEquals(referenceRate, response.rate());
            assertFalse(response.isFixedRate());
            assertNotNull(response.interest());
            assertTrue(response.interest().compareTo(BigDecimal.ZERO) > 0);
        }

        @Test
        @DisplayName("Debe aplicar spread de 2% en tasa variable")
        void calculateVariableInterest_appliesSpread() throws LoanValidationException {
            BigDecimal principal = new BigDecimal("10000");
            BigDecimal referenceRate = new BigDecimal("10");
            int term = 12;

            InterestResponse response = calculator.calculateInterest(principal, term, referenceRate, false);

            BigDecimal expectedRateWithSpread = new BigDecimal("12");
            BigDecimal expectedInterest = new BigDecimal("1200.00");
            assertEquals(0, response.interest().compareTo(expectedInterest));
        }
    }

    @Nested
    @DisplayName("Validaciones de parámetros")
    class ParameterValidationTests {

        @Test
        @DisplayName("Debe lanzar excepción cuando el monto es menor al mínimo")
        void shouldThrowException_whenAmountBelowMinimum() {
            BigDecimal amount = new BigDecimal("500");
            int term = 12;
            BigDecimal rate = new BigDecimal("10");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().contains("1000"));
            assertEquals("VALIDATION_ERROR", exception.getErrorCode());
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando el monto excede el máximo")
        void shouldThrowException_whenAmountExceedsMaximum() {
            BigDecimal amount = new BigDecimal("2000000");
            int term = 12;
            BigDecimal rate = new BigDecimal("10");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().contains("1000000"));
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando el plazo es menor al mínimo")
        void shouldThrowException_whenTermBelowMinimum() {
            BigDecimal amount = new BigDecimal("10000");
            int term = 0;
            BigDecimal rate = new BigDecimal("10");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().contains("1"));
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando el plazo excede el máximo")
        void shouldThrowException_whenTermExceedsMaximum() {
            BigDecimal amount = new BigDecimal("10000");
            int term = 500;
            BigDecimal rate = new BigDecimal("10");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().contains("360"));
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando la tasa es cero")
        void shouldThrowException_whenRateIsZero() {
            BigDecimal amount = new BigDecimal("10000");
            int term = 12;
            BigDecimal rate = BigDecimal.ZERO;

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().toLowerCase().contains("tasa"));
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando la tasa es negativa")
        void shouldThrowException_whenRateIsNegative() {
            BigDecimal amount = new BigDecimal("10000");
            int term = 12;
            BigDecimal rate = new BigDecimal("-5");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().toLowerCase().contains("tasa"));
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando el monto es null")
        void shouldThrowException_whenAmountIsNull() {
            BigDecimal amount = null;
            int term = 12;
            BigDecimal rate = new BigDecimal("10");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertNotNull(exception.getMessage());
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando la tasa es null")
        void shouldThrowException_whenRateIsNull() {
            BigDecimal amount = new BigDecimal("10000");
            int term = 12;
            BigDecimal rate = null;

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertNotNull(exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Casos extremos")
    class EdgeCases {

        @Test
        @DisplayName("Debe calcular correctamente con monto mínimo exacto")
        void calculateInterest_atMinimumAmount() throws LoanValidationException {
            BigDecimal amount = new BigDecimal("1000");
            BigDecimal rate = new BigDecimal("12");
            int term = 1;

            InterestResponse response = calculator.calculateInterest(amount, term, rate, true);

            assertNotNull(response);
            assertEquals(new BigDecimal("10.00"), response.interest());
        }

        @Test
        @DisplayName("Debe calcular correctamente con monto máximo exacto")
        void calculateInterest_atMaximumAmount() throws LoanValidationException {
            BigDecimal amount = new BigDecimal("1000000");
            BigDecimal rate = new BigDecimal("12");
            int term = 1;

            InterestResponse response = calculator.calculateInterest(amount, term, rate, true);

            assertNotNull(response);
            assertEquals(new BigDecimal("10000.00"), response.interest());
        }

        @Test
        @DisplayName("Debe calcular correctamente con plazo mínimo exacto")
        void calculateInterest_atMinimumTerm() throws LoanValidationException {
            BigDecimal amount = new BigDecimal("10000");
            BigDecimal rate = new BigDecimal("12");
            int term = 1;

            InterestResponse response = calculator.calculateInterest(amount, term, rate, true);

            assertNotNull(response);
            assertEquals(new BigDecimal("100.00"), response.interest());
        }

        @Test
        @DisplayName("Debe calcular correctamente con plazo máximo exacto")
        void calculateInterest_atMaximumTerm() throws LoanValidationException {
            BigDecimal amount = new BigDecimal("10000");
            BigDecimal rate = new BigDecimal("12");
            int term = 360;

            InterestResponse response = calculator.calculateInterest(amount, term, rate, true);

            assertNotNull(response);
            assertEquals(new BigDecimal("36000.00"), response.interest());
        }
    }
}
```
