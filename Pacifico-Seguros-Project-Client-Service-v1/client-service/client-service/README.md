# client-service

Microservicio cliente (cliente HTTP reactivo)

## Resumen
Este microservicio actúa como cliente hacia un servicio de datos externo (`/users`) usando WebFlux (`WebClient`) y devuelve un flujo reactivo (`Flux<UserDTO>`) con usuarios procesados.

## Arquitectura y decisiones
- Framework: Spring Boot con WebFlux.
- Cliente HTTP: `WebClient` (no bloqueante).
- Modelo: `UserDTO` (Java record) para inmutabilidad.
- Manejo de errores: `ExternalServiceException` + `GlobalExceptionHandler` (@ControllerAdvice).
- Tests: JUnit 5 + reactor-test + Mockito para mocking de WebClient.
- Cobertura: JaCoCo configurado en el pom; el informe se genera en `target/site/jacoco`.

## Endpoints
- `GET /api/client/users` : devuelve un `Flux<UserDTO>` con usuarios cuyo nombre comienza por 'G' y con el nombre prefijado por "Procesado: ".

## Cómo ejecutar (local)
1. Compilar y ejecutar tests:

```cmd
cd client-service\client-service
mvnw.cmd test
```

2. Ejecutar la aplicación:

```cmd
mvnw.cmd spring-boot:run
```

La app por defecto arranca en el puerto `8080` (ver `src/main/resources/application.yaml`).

## Configuración
- El bean `WebClient` está definido en `WebClientConfig` con baseUrl `http://localhost:8081`.
  - Recomendación: mover esa URL a `application.yaml` (por ejemplo `external.dataservice.base-url`) y usar `@Value` o `@ConfigurationProperties`.

## Tests
- Los tests se encuentran en `src/test/java` y cubren:
  - `ClientService` (lógica reactiva de filtrado y mapeo).
  - `ClientService` con `WebClient` (mocks de respuestas 2xx y no-2xx).
  - `ClientController` y `GlobalExceptionHandler`.
  - `WebClientConfig`, `UserDTO` y `ExternalServiceException`.

Para ejecutar los tests:

```cmd
mvnw.cmd test
```

Los reportes de JaCoCo se generan en `target/site/jacoco`.

## Sugerencias para producción
- Externalizar la URL base y parámetros de timeout.
- Añadir retries y circuit breaker (Resilience4j) para llamadas a servicios externos.
- Añadir métricas y trazabilidad (Micrometer / OpenTelemetry).

## Contacto

