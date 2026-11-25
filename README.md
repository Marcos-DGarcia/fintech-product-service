# fintech-product-service

Microservicio responsable de administrar productos financieros de la plataforma Fintech: cuentas, tarjetas de débito/crédito y transacciones.

## Tecnologías

- Java 21
- Spring Boot 4.1.3
- Spring Data JPA / Hibernate
- MySQL para ejecución real y H2 para pruebas
- Bean Validation
- MapStruct 1.6.3
- JUnit 5, Mockito y Spring Data JPA Test
- Springdoc OpenAPI / Swagger UI

## Arquitectura

El proyecto utiliza una arquitectura hexagonal simplificada:

```text
Controller -> Application Service -> Domain Port -> Persistence Adapter -> JpaRepository -> MySQL
```

Los controladores trabajan con DTOs, los servicios contienen las reglas de aplicación y los adaptadores conectan los puertos del dominio con Spring Data JPA.

## Modelo de dominio

`Product` es la raíz abstracta. `Account` y `Card` son productos; `DebitCard` y `CreditCard` heredan de `Card`. La estrategia JPA es `JOINED`, por lo que Hibernate mantiene una tabla para la raíz y tablas específicas para cada subtipo. `Transaction` es una entidad independiente que puede asociarse opcionalmente a una cuenta origen y/o destino según el tipo de operación.

## Configuración

Para ejecución con MySQL, configurar variables de entorno equivalentes a la configuración de `application.yaml`:

```text
DB_URL=jdbc:mysql://localhost:3306/fintech_products
DB_USERNAME=...
DB_PASSWORD=...
```

Las pruebas utilizan H2 en memoria y `create-drop`, sin modificar datos de MySQL.

## Ejecución

```powershell
.\mvnw.cmd spring-boot:run
.\mvnw.cmd clean verify
```

## Endpoints

| Método | Ruta | Propósito |
|---|---|---|
| GET | `/products` | Lista productos |
| GET | `/products/{id}` | Consulta un producto |
| GET | `/products/user/{userId}` | Lista productos de un usuario |
| POST | `/accounts` | Crea una cuenta |
| GET | `/accounts` | Lista cuentas |
| GET | `/accounts/{id}` | Consulta una cuenta |
| GET | `/accounts/user/{userId}` | Lista cuentas de un usuario |
| POST | `/cards/debit` | Crea tarjeta de débito |
| POST | `/cards/credit` | Crea tarjeta de crédito |
| GET | `/cards/{id}` | Consulta una tarjeta |
| GET | `/cards/user/{userId}` | Lista tarjetas de un usuario |
| POST | `/transactions` | Ejecuta depósito, extracción o transferencia |
| GET | `/transactions` | Lista transacciones |
| GET | `/transactions/account/{accountId}` | Consulta transacciones de una cuenta |

Las respuestas de error tienen `timestamp`, `status` y `error`. Se utilizan 400 para datos inválidos, 404 para recursos inexistentes, 422 para saldo insuficiente y 500 para errores inesperados.

## Swagger

Con la aplicación ejecutándose, la documentación está disponible en:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Pruebas

Las pruebas cubren persistencia con herencia `JOINED`, creación y validación de cuentas, tarjetas, depósitos, saldo insuficiente y transferencias inválidas. Los tests unitarios usan Mockito y los de persistencia usan H2.

La integración futura con `fintech-user-service` puede utilizar `GET /products/user/{userId}` y `ProductResponseDTO`, sin exponer entidades JPA.
