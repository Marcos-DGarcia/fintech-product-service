# Fintech Product Service

Microservicio de gestión de productos financieros desarrollado con **Java 21 y Spring Boot**, como parte del trabajo práctico integrador de la **Diplomatura en Desarrollo de Software FinTech: IA y Microservicios**.

Permite administrar cuentas bancarias, tarjetas de débito y crédito, realizar operaciones financieras y consultar los productos asociados a cada usuario.

El microservicio se integra con User Service mediante **Spring Cloud OpenFeign y Netflix Eureka**, y obtiene su configuración desde **Spring Cloud Config Server**.

## 1. Tecnologías utilizadas

| Tecnología | Aplicación |
|---|---|
| Java 21 | Lenguaje de programación |
| Spring Boot 4.1.3 | Framework principal |
| Spring Cloud 2025.1.5 | Integración de microservicios |
| Spring Data JPA / Hibernate | Persistencia de datos |
| MySQL | Base de datos relacional |
| Netflix Eureka Client | Registro y descubrimiento de servicios |
| Spring Cloud Config Client | Configuración centralizada |
| MapStruct | Conversión entre entidades y DTOs |
| Java Records | Definición de DTOs |
| Jakarta Bean Validation | Validación de solicitudes |
| Maven | Gestión de dependencias y compilación |
| JUnit 5 / Mockito | Pruebas automatizadas |
| H2 | Base de datos para pruebas |
| Swagger / OpenAPI | Documentación de endpoints |

## 2. Arquitectura del proyecto

Product Service utiliza una **arquitectura hexagonal simplificada**, que separa el dominio financiero de los componentes técnicos.

La estructura principal está organizada en tres capas:

### Domain

Contiene los modelos y contratos del negocio financiero.

Incluye entidades como:

- `Product`: clase base de los productos financieros.
- `Account`: representación de una cuenta bancaria.
- `Card`: clase base de las tarjetas.
- `DebitCard`: tarjeta de débito vinculada a una cuenta.
- `CreditCard`: tarjeta de crédito con límite disponible.
- `Transaction`: representación de una operación financiera.

También contiene los puertos que definen los contratos necesarios para acceder a la persistencia.

### Application

Contiene los servicios que implementan los casos de uso y las reglas de negocio.

Entre sus responsabilidades se encuentran:

- Crear y consultar cuentas.
- Crear y consultar tarjetas.
- Realizar depósitos y retiros.
- Ejecutar transferencias.
- Consultar productos por usuario.
- Validar condiciones para desactivar cuentas.

### Infrastructure

Contiene las implementaciones técnicas utilizadas por el sistema.

Se encarga de:

- Exponer endpoints REST mediante controladores.
- Acceder a MySQL utilizando Spring Data JPA.
- Implementar los contratos de persistencia.
- Configurar e integrar los componentes de Spring.

### Estructura general

```text
src/main/java/com/marcos/fintech_productservice/
│
├── domain/
│   ├── model/
│   │   ├── Product
│   │   ├── Account
│   │   ├── Card
│   │   ├── DebitCard
│   │   ├── CreditCard
│   │   └── Transaction
│   └── port/
│
├── application/
│   └── service/
│       ├── ProductService
│       ├── AccountService
│       ├── CardService
│       └── TransactionService
│
├── infrastructure/
│   ├── persistence/
│   ├── web/
│   │   ├── ProductController
│   │   ├── AccountController
│   │   ├── CardController
│   │   └── TransactionController
│   └── config/
│       └── ProductDemoDataLoader
│
└── dto/
```

Esta organización permite mantener las reglas de negocio separadas de los mecanismos de acceso a datos y de las solicitudes HTTP.

### DTOs y MapStruct

La aplicación utiliza DTOs para recibir y devolver información sin exponer directamente las entidades persistidas.

Los DTOs se implementan mediante **Java Records**, y MapStruct permite automatizar las conversiones entre modelos y objetos de transferencia de datos.

## 3. Funcionalidades principales

### Gestión de productos

- Consultar todos los productos financieros.
- Buscar un producto por ID.
- Consultar productos asociados a un usuario.
- Obtener información de cuentas y tarjetas mediante una respuesta unificada.

### Gestión de cuentas

- Crear cuentas bancarias.
- Consultar cuentas existentes.
- Buscar cuentas por usuario.
- Realizar depósitos.
- Realizar retiros.
- Desactivar las cuentas de un usuario cuando sus saldos sean cero.

### Gestión de tarjetas

- Crear tarjetas de débito asociadas a cuentas.
- Crear tarjetas de crédito.
- Consultar tarjetas por ID.
- Consultar tarjetas pertenecientes a un usuario.

### Transacciones

- Transferir dinero entre cuentas.
- Consultar el historial de transacciones.
- Consultar transacciones asociadas a una cuenta.

El endpoint de creación de transacciones admite operaciones de tipo `TRANSFER`. Los depósitos y retiros se realizan mediante los endpoints de cuentas.

## 4. Integración entre microservicios

El sistema está compuesto por varios servicios independientes:

```text
                 Git Config Repository
                          |
                          v
                    Config Server
                        :8888
                          |
                ---------------------
                |                   |
                v                   v
           User Service       Product Service
              :8081                :8080
                |                   |
                |----- OpenFeign -->|
                |                   |
                ------ Eureka -------
                        :8761

                |                   |
                v                   v
           fintech_users      fintech_products
               MySQL               MySQL
```

Product Service se registra en Eureka con el nombre:

`fintech-product-service`

User Service puede consultar los productos de un usuario mediante OpenFeign.

### Ejemplo de integración

**Solicitud a User Service:**

```http
GET http://localhost:8081/users/1/products
```

User Service utiliza OpenFeign para consultar:

```http
GET http://localhost:8080/products/user/1
```

Product Service devuelve una lista con las cuentas y tarjetas asociadas al identificador solicitado.

Cada microservicio administra su propia base de datos. La asociación entre usuarios y productos se realiza mediante el campo `userId`.

## 5. Requisitos previos

Para ejecutar el proyecto se necesita:

- JDK 21.
- MySQL instalado y funcionando.
- Config Server disponible en el puerto `8888`.
- Eureka Server disponible en el puerto `8761`.
- Variables de entorno configuradas para conectarse a MySQL.

Para realizar las pruebas de integración, User Service también debe estar funcionando en el puerto `8081`.

El proyecto incluye **Maven Wrapper**, por lo que no es necesario instalar Maven globalmente.

## 6. Base de datos

Product Service utiliza una base de datos MySQL independiente.

**Nombre:** `fintech_products`

### Creación automática

La configuración centralizada incluye:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/fintech_products?createDatabaseIfNotExist=true
```

Esta propiedad permite crear automáticamente la base de datos si todavía no existe, siempre que el usuario de MySQL tenga los permisos necesarios.

La configuración de Hibernate utiliza:

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update
```

Hibernate crea las tablas faltantes y administra las actualizaciones compatibles del esquema.

No es necesario ejecutar scripts SQL manuales para crear la base y sus tablas cuando el usuario de MySQL dispone de los permisos correspondientes.

Los productos y las transacciones se conservan entre ejecuciones de la aplicación.

## 7. Configuración centralizada

Product Service utiliza **Spring Cloud Config Client** para obtener sus propiedades desde Config Server.

El archivo local `src/main/resources/application.yml` contiene:

```yaml
spring:
  application:
    name: fintech-product-service

  config:
    import: "configserver:http://localhost:8888"
```

Las propiedades principales se encuentran en el repositorio `fintech-config-repo`.

Los archivos relevantes son:

- `application.yml`: configuración compartida, incluida la conexión con Eureka.
- `fintech-product-service.yml`: puerto, conexión MySQL y propiedades de Hibernate.

### Variables de entorno

| Variable | Descripción |
|---|---|
| `DB_USERNAME` | Usuario de MySQL |
| `DB_PASSWORD` | Contraseña de MySQL |

Las variables deben estar disponibles al iniciar Product Service.

En IntelliJ IDEA pueden configurarse desde:

**Run → Edit Configurations → Environment variables**

Las credenciales no se almacenan directamente en los archivos YAML versionados.

Config Server utiliza adicionalmente `CONFIG_REPO_URI` para localizar el repositorio Git que contiene las configuraciones. Esa variable pertenece a la configuración de Config Server.

## 8. Datos de demostración

El proyecto incluye la clase `ProductDemoDataLoader`, que implementa `CommandLineRunner`.

Al iniciar Product Service, el cargador verifica la existencia de las cuentas y tarjetas de demostración y crea únicamente los registros faltantes.

### Datos iniciales

| Usuario | Producto | Datos |
|---|---|---|
| Ana Torres | Cuenta bancaria | ARS, saldo inicial $1.500 |
| Ana Torres | Tarjeta de débito | Asociada a su cuenta |
| Ana Torres | Tarjeta de crédito | Límite $10.000 |
| Bruno Lopez | Cuenta bancaria | ARS, saldo inicial $0 |
| Bruno Lopez | Tarjeta de débito | Asociada a su cuenta |
| Carla Medina | Cuenta bancaria | ARS, saldo inicial $0 |
| Carla Medina | Tarjeta de crédito | Límite $5.000 |

### Identificación de productos

Las cuentas de demostración utilizan los números:

- `ACC-DEMO-001`
- `ACC-DEMO-002`
- `ACC-DEMO-003`

El cargador comprueba los números de cuenta y de tarjeta antes de crear los registros.

El saldo inicial de Ana se deposita únicamente cuando se crea su cuenta. Los reinicios posteriores no repiten el depósito.

Las tarjetas nuevas se crean con una fecha de vencimiento futura.

### Asociación con usuarios

La carga académica utiliza los siguientes identificadores:

| Usuario | userId |
|---|---|
| Ana Torres | 1 |
| Bruno Lopez | 2 |
| Carla Medina | 3 |

Estos IDs corresponden a una carga inicial de User Service sobre una base vacía con generación consecutiva de identificadores.

**Importante:** si la base de usuarios ya contiene registros, los IDs pueden ser diferentes. En ese caso, deben verificarse los identificadores reales y ajustar las constantes de `ProductDemoDataLoader` antes de iniciar Product Service.

Product Service no consulta automáticamente los datos personales de los usuarios durante la carga inicial.

### Prevención de duplicados

El cargador es reutilizable entre ejecuciones:

- No vuelve a crear cuentas existentes.
- No vuelve a crear tarjetas encontradas.
- No repite el depósito inicial.
- Conserva los productos creados previamente.
- No reactiva automáticamente productos existentes que se encuentren desactivados.

Esto permite reiniciar el microservicio sin duplicar los productos de demostración.

## 9. Ejecución del proyecto

### Orden recomendado

Antes de iniciar los microservicios, MySQL debe estar funcionando.

Iniciar los componentes de la siguiente manera:

| Orden | Aplicación | Puerto |
|---|---|---|
| 1 | `fintech-config-server` | 8888 |
| 2 | `fintech-eureka-server` | 8761 |
| 3 | `fintech-user-service` | 8081 |
| 4 | `fintech-product-service` | 8080 |

Se recomienda iniciar User Service antes que Product Service en una instalación nueva para que los usuarios de demostración estén registrados antes de crear sus productos.

Las consultas que utilizan OpenFeign deben realizarse cuando ambos microservicios estén disponibles.

### Iniciar Product Service

Desde IntelliJ IDEA, ejecutar la clase principal de Spring Boot del proyecto.

También puede iniciarse desde la raíz del repositorio.

**Windows:**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

Las variables de entorno de MySQL deben estar configuradas previamente.

### Verificar el registro en Eureka

Dashboard:

http://localhost:8761

Product Service debe aparecer como:

`FINTECH-PRODUCT-SERVICE` — **UP**

## 10. API REST

La API está documentada mediante Swagger/OpenAPI.

**Swagger UI:**

http://localhost:8080/swagger-ui/index.html

**Especificación OpenAPI:**

http://localhost:8080/v3/api-docs

La API dispone de **17 endpoints REST**, organizados en cuatro controladores.

### Products — Gestión de productos

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/products` | Consultar todos los productos |
| GET | `/products/{id}` | Buscar producto por ID |
| GET | `/products/user/{userId}` | Consultar productos asociados a un usuario |

### Accounts — Gestión de cuentas

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/accounts` | Crear cuenta bancaria |
| GET | `/accounts` | Consultar todas las cuentas |
| GET | `/accounts/{id}` | Buscar cuenta por ID |
| GET | `/accounts/user/{userId}` | Consultar cuentas de un usuario |
| PUT | `/accounts/user/{userId}/deactivate` | Desactivar cuentas de un usuario |
| POST | `/accounts/{id}/deposit` | Realizar depósito |
| POST | `/accounts/{id}/withdraw` | Realizar retiro |

### Cards — Gestión de tarjetas

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/cards/debit` | Crear tarjeta de débito |
| POST | `/cards/credit` | Crear tarjeta de crédito |
| GET | `/cards/{id}` | Consultar tarjeta por ID |
| GET | `/cards/user/{userId}` | Consultar tarjetas de un usuario |

### Transactions — Gestión de transacciones

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/transactions` | Realizar transferencia entre cuentas |
| GET | `/transactions` | Consultar todas las transacciones |
| GET | `/transactions/account/{accountId}` | Consultar transacciones de una cuenta |

## 11. Ejemplos de solicitudes

### Crear una cuenta

**Solicitud:**

```http
POST http://localhost:8080/accounts
Content-Type: application/json
```

**Body:**

```json
{
  "userId": 1,
  "accountNumber": "ACC-EXAMPLE-001",
  "currency": "ARS"
}
```

**Respuesta exitosa:** HTTP 200 OK.

### Realizar un depósito

```http
POST http://localhost:8080/accounts/1/deposit?amount=1500.00
```

El importe se envía mediante el parámetro `amount`.

La operación actualiza el saldo de la cuenta y devuelve su información actualizada.

**Respuesta exitosa:** HTTP 200 OK.

### Realizar un retiro

```http
POST http://localhost:8080/accounts/1/withdraw?amount=500.00
```

**Respuesta exitosa:** HTTP 200 OK, siempre que se cumplan las validaciones de negocio.

### Crear una tarjeta de débito

```http
POST http://localhost:8080/cards/debit
Content-Type: application/json
```

**Body:**

```json
{
  "userId": 1,
  "accountId": 1,
  "cardNumber": "4500000000000099",
  "expirationDate": "2030-12-31"
}
```

El campo `accountId` debe corresponder a una cuenta existente y válida para la operación.

### Crear una tarjeta de crédito

```http
POST http://localhost:8080/cards/credit
Content-Type: application/json
```

**Body:**

```json
{
  "userId": 1,
  "cardNumber": "5500000000000099",
  "expirationDate": "2030-12-31",
  "creditLimit": 25000.00
}
```

**Respuesta exitosa:** HTTP 200 OK.

### Realizar una transferencia

```http
POST http://localhost:8080/transactions
Content-Type: application/json
```

**Body:**

```json
{
  "type": "TRANSFER",
  "originAccountId": 1,
  "destinationAccountId": 2,
  "amount": 100.00
}
```

Los identificadores deben corresponder a cuentas existentes y la operación debe cumplir las condiciones de negocio.

El controlador admite únicamente transacciones de tipo `TRANSFER`.

### Consultar productos de un usuario

```http
GET http://localhost:8080/products/user/1
```

**Respuesta exitosa:** HTTP 200 OK, con un arreglo de cuentas y tarjetas asociadas al usuario.

Los IDs utilizados en estos ejemplos son ilustrativos y deben ajustarse a los registros existentes.

## 12. Validaciones y reglas de negocio

La aplicación utiliza **Jakarta Bean Validation** para validar los datos recibidos mediante DTOs.

Entre las validaciones implementadas se encuentran:

- Identificadores obligatorios y positivos.
- Números de cuenta y tarjeta obligatorios.
- Fechas de vencimiento futuras.
- Límites de crédito positivos.
- Validaciones de importes y operaciones financieras.

### Desactivación de cuentas

El endpoint:

```http
PUT http://localhost:8080/accounts/user/{userId}/deactivate
```

permite desactivar las cuentas de un usuario cuando sus saldos son iguales a cero.

Cuando alguna cuenta presenta un saldo distinto de cero, la operación se rechaza mediante una excepción de negocio.

Esta regla también interviene en la desactivación de usuarios gestionada por User Service.

### Gestión de errores

Los controladores documentan respuestas HTTP para operaciones exitosas y situaciones de error, incluyendo solicitudes inválidas, recursos inexistentes y conflictos de negocio.

La correspondencia entre cada excepción y su código HTTP depende del manejo de excepciones implementado en el servicio.

Los casos de error se verificarán mediante pruebas manuales de la API.

## 13. Pruebas automatizadas

El proyecto incluye pruebas automatizadas con **JUnit 5, Mockito y H2**.

Se utilizan pruebas unitarias para verificar las reglas de negocio y pruebas de persistencia para comprobar las operaciones de acceso a datos.

La configuración de pruebas es independiente de la base MySQL y del Config Server utilizado durante la ejecución normal.

### Ejecutar las pruebas

Desde la raíz del proyecto:

**Windows:**

```powershell
.\mvnw.cmd clean verify
```

**Linux / macOS:**

```bash
./mvnw clean verify
```

### Última verificación

```text
Tests run: 21
Failures: 0
Errors: 0

BUILD SUCCESS
```

Adicionalmente, se verificó la ejecución del microservicio con MySQL y la carga de productos de demostración.

Después de reiniciar Product Service, los 13 productos existentes en la base de desarrollo conservaron sus identificadores y fechas de creación, sin generar duplicados.

Esta comprobación incluyó tanto productos creados manualmente durante las pruebas como los incorporados por `ProductDemoDataLoader`.

## 14. Revisión de código con GitHub Copilot

Como parte del trabajo práctico integrador, se realizó una revisión técnica del código fuente mediante **GitHub Copilot**, utilizando la rama `main` del repositorio.

Durante la revisión se analizaron las reglas de negocio financieras, validaciones, operaciones sobre cuentas y tarjetas, transferencias, persistencia, manejo de excepciones y arquitectura hexagonal simplificada.

### Mejoras implementadas

A partir de los hallazgos identificados por Copilot se incorporaron las siguientes correcciones:

- **Validación de monedas en transferencias:** se impide transferir dinero entre cuentas con monedas diferentes sin un mecanismo de conversión. Las operaciones inválidas devuelven HTTP 400.
- **Validación de cuentas activas:** se impide emitir tarjetas de débito asociadas a cuentas bancarias inactivas. Las solicitudes inválidas devuelven HTTP 400.

Ambas correcciones fueron verificadas mediante pruebas manuales en Postman.

También se ejecutó `mvnw clean verify`, obteniendo **21 pruebas aprobadas, sin fallos ni errores**.

### Informe de revisión

El detalle de los hallazgos identificados por Copilot, las decisiones técnicas tomadas y las verificaciones realizadas se encuentra disponible en:

**[Ver informe de revisión con GitHub Copilot](docs/COPILOT_REVIEW.md)**

Las modificaciones implementadas pueden consultarse en el historial de commits del repositorio.

## 15. Proyecto académico

**Diplomatura en Desarrollo de Software FinTech: IA y Microservicios**

Trabajo práctico integrador — Noviembre de 2026.

Product Service forma parte de un ecosistema compuesto por:

- Fintech User Service.
- Fintech Product Service.
- Fintech Eureka Server.
- Fintech Config Server.
- Fintech Config Repo.

El proyecto demuestra la implementación de arquitectura hexagonal simplificada, APIs REST, persistencia relacional, programación orientada a objetos, herencia, DTOs, MapStruct, comunicación entre microservicios, descubrimiento de servicios y configuración centralizada.