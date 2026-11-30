# Revisión de código con GitHub Copilot — Product Service

**Proyecto:** Fintech Product Service  
**Rama revisada:** `main`  
**Commit analizado por Copilot:** `c3a6a5a`  
**Fecha de revisión:** 30/11/2026  
**Herramienta:** GitHub Copilot Chat

## 1. Objetivo

Realizar una revisión técnica del microservicio para identificar errores funcionales, inconsistencias de negocio y posibles problemas de integración.

La revisión fue realizada mediante análisis estático del código publicado en GitHub. Posteriormente se evaluaron los resultados y se realizaron correcciones y pruebas locales.

## 2. Hallazgos identificados

### Hallazgo 1 — Transferencias entre monedas diferentes

**Clasificación:** Importante  
**Archivo:** `TransactionService.java`  
**Estado:** Corregido y verificado.

**Problema identificado:**

El servicio permitía transferir dinero entre cuentas con monedas distintas sin realizar conversión.

**Corrección implementada:**

Se incorporó una validación que compara las monedas de las cuentas antes de efectuar el retiro y el depósito.

Si las monedas no coinciden, se rechaza la transferencia mediante `IllegalArgumentException`.

**Verificación realizada:**

- Transferencia desde cuenta ARS hacia cuenta USD.
- Respuesta obtenida: HTTP 400 Bad Request.
- Mensaje: `Transfers between different currencies are not allowed`.

### Hallazgo 2 — Creación de tarjetas de débito para cuentas inactivas

**Clasificación:** Importante  
**Archivo:** `CardService.java`  
**Estado:** Corregido y verificado.

**Problema identificado:**

Se permitía crear una tarjeta de débito vinculada a una cuenta bancaria inactiva.

**Corrección implementada:**

Se agregó una validación del estado de la cuenta antes de persistir la tarjeta.

Cuando la cuenta se encuentra inactiva, se lanza `AccountInactiveException`.

**Verificación realizada:**

- Intento de crear una tarjeta de débito para una cuenta inactiva.
- Respuesta obtenida: HTTP 400 Bad Request.
- Mensaje: `Cannot create a debit card for an inactive account`.

### Hallazgo 3 — Concurrencia en operaciones sobre saldos

**Clasificación:** Importante  
**Resultado:** Riesgo técnico evaluado.

Copilot identificó posibles inconsistencias ante operaciones concurrentes que modifican el mismo saldo.

No se incorporaron mecanismos adicionales de concurrencia durante esta revisión académica.

### Hallazgo 4 — Carga automática de datos de demostración

**Clasificación:** Importante  
**Resultado:** Comportamiento intencional.

La ejecución automática de `ProductDemoDataLoader` forma parte del diseño de la demostración académica.

La carga identifica productos existentes para evitar duplicaciones durante reinicios normales.

### Hallazgo 5 — Pruebas de integración de transferencias

**Clasificación:** Mejora opcional  
**Resultado:** Evaluado sin cambios adicionales.

Copilot identificó oportunidades para ampliar las pruebas de persistencia y atomicidad de transferencias.

Se conservaron las pruebas existentes y se realizaron comprobaciones funcionales mediante Postman.

### Hallazgo 6 — Uso parcial de MapStruct

**Clasificación:** Mejora opcional  
**Resultado:** Implementación conservada.

Se verificó que algunos mappers utilizan métodos manuales para construir DTOs.

Se mantuvo la implementación existente, considerando que no se identificó un error funcional asociado.

## 3. Verificaciones posteriores

Después de incorporar las correcciones:

- Se ejecutó `mvnw clean verify`.
- Se obtuvieron **21 pruebas exitosas, sin fallos ni errores**.
- Se comprobaron las dos nuevas validaciones mediante Postman.
- Ambas solicitudes inválidas devolvieron HTTP 400.

## 4. Resultado de la revisión

La revisión permitió identificar y corregir dos reglas de negocio relevantes para la consistencia funcional de Product Service.

Los demás hallazgos fueron evaluados en relación con el alcance académico del proyecto.

Las correcciones se incorporaron al código y se publicaron en GitHub mediante un commit identificado con la revisión de Copilot.

**Repositorio:** https://github.com/Marcos-DGarcia/fintech-product-service

**Conclusión:** revisión realizada, hallazgos evaluados y correcciones funcionales verificadas.