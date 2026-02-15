# 🚀 Reto Técnico: Microservicios Reactivos con Spring Boot 3

Este repositorio contiene la solución al reto técnico de desarrollo de microservicios utilizando un paradigma de **programación reactiva** y **funcional**. La arquitectura se basa en dos microservicios desacoplados que se comunican entre sí para procesar información de usuarios.

## 🛠️ Tecnologías Utilizadas

* **Java 17**: Uso de **Records** para inmutabilidad y **Programación Funcional** (Streams, Lambdas, Predicates).
* **Spring Boot 3.x**: Framework principal.
* **Spring WebFlux**: Para endpoints no bloqueantes y manejo de flujos reactivos (`Mono` y `Flux`).
* **Spring Data R2DBC**: Persistencia reactiva.
* **H2 Database**: Base de datos en memoria para pruebas rápidas.
* **WebClient**: Para la comunicación asíncrona entre microservicios.
* **JUnit 5 & Mockito**: Para pruebas unitarias y mocks de dependencias.

---

## 🏗️ Estructura del Proyecto

El proyecto está dividido en dos módulos principales:

1.  **`data-service` (Puerto 8081)**: 
    * Gestiona el acceso a la base de datos H2.
    * Expone la información cruda de los usuarios.
    * Utiliza un archivo `schema.sql` para la carga inicial de datos (Goku, Vegeta).
2.  **`client-service` (Puerto 8080)**: 
    * Actúa como orquestador.
    * Consume el `data-service` mediante **WebClient**.
    * Aplica lógica de negocio funcional (filtrado y transformación) antes de entregar la respuesta.
