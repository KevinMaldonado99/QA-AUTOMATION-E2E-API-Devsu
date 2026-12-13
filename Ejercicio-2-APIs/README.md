# EJERCICIO 2 - AUTOMATIZACIÓN DE PRUEBAS API
## Demoblaze - Signup y Login

### 1. DESCRIPCIÓN DEL PROYECTO

Este proyecto consiste en la automatización de pruebas de servicios REST de la aplicación Demoblaze, utilizando Karate Framework.

Se realizaron pruebas sobre los servicios de registro de usuarios (Signup) e inicio de sesión (Login), verificando las solicitudes enviadas, las respuestas recibidas y el cumplimiento de los resultados esperados.

### 2. TECNOLOGÍAS UTILIZADAS

- Java JDK 17
- Apache Maven
- Karate Framework 1.4.1
- JUnit 5
- IntelliJ IDEA

### 3. ENDPOINTS UTILIZADOS

**Registro de usuarios (Signup)**

POST https://api.demoblaze.com/signup

**Inicio de sesión (Login)**

POST https://api.demoblaze.com/login

URL base:

https://api.demoblaze.com

### 4. ESTRUCTURA DEL PROYECTO

Ejercicio-2-APIs/

- src/
  - test/
    - java/
      - runners/
        - TestRunner.java
    - resources/
      - features/
        - signup.feature
        - login.feature
      - data/
- pom.xml
- .gitignore
- README.txt
- CONCLUSIONES.txt

### 5. CASOS DE PRUEBA IMPLEMENTADOS

Se implementaron cuatro escenarios de prueba:

**ESCENARIO 1: Crear un nuevo usuario en Signup**

- Se genera un nombre de usuario dinámico.
- Se envía una solicitud POST al endpoint /signup.
- Se valida el código de respuesta HTTP 200.
- Se verifica la respuesta exitosa del registro.

**ESCENARIO 2: Intentar crear un usuario ya existente**

- Se registra un usuario nuevo.
- Se vuelve a enviar la misma solicitud con las mismas credenciales.
- Se valida el código de respuesta HTTP 200.
- Se verifica el mensaje de error: "This user already exist."

**ESCENARIO 3: Login con credenciales correctas**

- Se genera un usuario dinámico.
- Se registra el usuario mediante el endpoint /signup.
- Se envía una solicitud POST al endpoint /login con las credenciales registradas.
- Se verifica que la respuesta contenga el texto "Auth_token:".

**ESCENARIO 4: Login con contraseña incorrecta**

- Se genera y registra un usuario nuevo.
- Se utiliza una contraseña diferente a la registrada.
- Se envía una solicitud POST al endpoint /login.
- Se verifica el mensaje de respuesta: "Wrong password."

### 6. CONFIGURACIÓN Y EJECUCIÓN

**Requisitos previos:**

- Tener instalado Java JDK 17.
- Tener instalado Apache Maven.
- Tener configurada la variable de entorno JAVA_HOME.

**Paso 1.** Abrir el proyecto Ejercicio-2-APIs en IntelliJ IDEA.

**Paso 2.** Verificar que Maven haya descargado las dependencias definidas en el archivo pom.xml.

**Paso 3.** Abrir la terminal de IntelliJ IDEA y ubicarse en la carpeta raíz del proyecto Ejercicio-2-APIs.

**Paso 4.** Ejecutar el siguiente comando:

mvn clean test

**Paso 5.** Esperar a que finalice la ejecución de los escenarios y verificar los resultados en la terminal.

### 7. RESULTADOS DE EJECUCIÓN

Durante la ejecución se muestran:

- Las solicitudes HTTP enviadas.
- Los endpoints utilizados.
- Los datos enviados en formato JSON.
- Los códigos de respuesta HTTP.
- Las respuestas obtenidas de la API.
- Los mensajes de validación de cada escenario.

Resultado de la última ejecución:

- Total de escenarios: 4
- Escenarios aprobados: 4
- Escenarios fallidos: 0
- Errores: 0
- Estado de ejecución: BUILD SUCCESS

### 8. REPORTE DE PRUEBAS

Karate genera automáticamente los reportes HTML después de ejecutar las pruebas.

Ubicación del reporte principal:

target/karate-reports/karate-summary.html

También se generan reportes individuales por archivo Feature dentro de la carpeta karate-reports.

Para visualizar los resultados, abrir el archivo karate-summary.html en un navegador web.

### 9. OBSERVACIONES

Los usuarios se generan dinámicamente mediante System.currentTimeMillis(), evitando conflictos con registros realizados en ejecuciones anteriores.

Cada escenario de login registra previamente un usuario para garantizar que las pruebas validen específicamente las credenciales correctas o incorrectas.

Las validaciones se realizan directamente sobre los servicios REST de Demoblaze, sin necesidad de interactuar con la interfaz gráfica de la aplicación.

---

**Proyecto:** Automatización de pruebas API - Demoblaze  
**Framework:** Karate 1.4.1  
**Lenguaje:** Java 17