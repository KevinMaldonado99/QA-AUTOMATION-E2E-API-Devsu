# QA Automation – E2E & API Testing

## Descripción general

Este repositorio contiene la implementación de dos ejercicios prácticos de automatización de pruebas, enfocados en validar el funcionamiento de una aplicación web y sus servicios REST mediante pruebas automatizadas.

Se desarrollaron escenarios de prueba positivos y negativos, aplicando herramientas y frameworks de automatización para verificar los resultados esperados y generar evidencias de ejecución.

## Estructura del repositorio

El proyecto está organizado en dos ejercicios independientes:

### 1. Ejercicio E2E – Automatización Web

**Carpeta:** `Ejercicio-1-E2E/`

Implementación de pruebas automatizadas End-to-End sobre la plataforma Demoblaze, utilizando Serenity BDD, Cucumber y Selenium WebDriver.

Escenarios implementados:

- Proceso de compra de productos.
- Validación de campos obligatorios del formulario.
- Verificación del comportamiento del carrito de compras vacío.

**Tecnologías utilizadas:**
- Java 17
- Maven
- Serenity BDD
- Cucumber
- Selenium WebDriver
- Screenplay Pattern
- JUnit 4

### 2. Ejercicio API – Automatización de servicios REST

**Carpeta:** `Ejercicio-2-APIs/`

Implementación de pruebas automatizadas para los servicios de registro (*signup*) y autenticación (*login*) de la API de Demoblaze, utilizando Karate Framework.

Escenarios implementados:

- Crear un nuevo usuario.
- Intentar registrar un usuario existente.
- Iniciar sesión con credenciales correctas.
- Intentar iniciar sesión con una contraseña incorrecta.

**Tecnologías utilizadas:**
- Java 17
- Maven
- Karate Framework 1.4.1
- JUnit 5

## Requisitos previos

Para ejecutar los proyectos se requiere:

- Java JDK 17.
- Apache Maven.
- IntelliJ IDEA u otro IDE compatible con proyectos Maven.

## Ejecución de las pruebas

Cada ejercicio cuenta con su propio archivo README, donde se detallan las instrucciones de configuración y ejecución.

De manera general, desde la terminal y dentro de la carpeta del ejercicio correspondiente, ejecutar:

```bash
mvn clean test
```

## Evidencias y reportes

Cada ejercicio incluye una carpeta de evidencias con capturas de ejecución y reportes generados por las herramientas de automatización utilizadas.

Estos archivos permiten consultar los escenarios ejecutados y sus respectivos resultados.

## Autor

**Kevin Maldonado**  
