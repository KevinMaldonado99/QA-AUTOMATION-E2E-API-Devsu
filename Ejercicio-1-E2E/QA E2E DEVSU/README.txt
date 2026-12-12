# DEMOBLAZE AUTOMATION TESTING

## Ejercicio 1: Automatización End-to-End (E2E)

### 1. Descripción

Este proyecto contiene pruebas funcionales automatizadas End-to-End (E2E) para la plataforma web [Demoblaze](https://www.demoblaze.com/).

El objetivo principal es automatizar y validar el flujo completo de compra de productos, incluyendo la gestión del carrito, la validación de los productos seleccionados y la finalización de la compra.

Adicionalmente, se incorporaron dos escenarios complementarios para evaluar validaciones del formulario de compra e identificar posibles defectos funcionales ante condiciones específicas.

La automatización está desarrollada utilizando el patrón Screenplay con Serenity BDD, Cucumber y Selenium WebDriver.

### 2. Tecnologías utilizadas

- Java 17
- Apache Maven 3.9.x
- Serenity BDD 3.6.12
- Cucumber
- Selenium WebDriver 4.8.0
- Screenplay Pattern
- JUnit 4
- Mozilla Firefox

### 3. Estructura del proyecto

```text
QA E2E DEVSU/
│
├── src/
│   └── test/
│       ├── java/
│       │   ├── pasosdefinitions/
│       │   ├── runners/
│       │   ├── tareas/
│       │   └── ui/
│       │
│       └── resources/
│           └── features/
│               ├── Acompra.feature
│               ├── validacion_Form.feature
│               └── carrito_Vacio.feature
│
├── pom.xml
└── serenity.properties
```

### 4. Escenarios automatizados

Se implementaron tres escenarios funcionales utilizando Gherkin y Cucumber. El primero corresponde al flujo principal solicitado en el ejercicio y los otros dos fueron incorporados como pruebas complementarias de validación.

**4.1. Escenario principal: Compra exitosa de dos productos**

Archivo: `Acompra.feature`

Este escenario automatiza el flujo completo de compra de dos productos en Demoblaze.

Validaciones realizadas:

- Agregar Samsung Galaxy S6 y Nokia Lumia 1520 al carrito.
- Verificar que ambos productos estén presentes.
- Validar los precios individuales y el total de la compra.
- Completar el formulario con los datos del cliente.
- Finalizar la compra.
- Verificar el mensaje y los detalles de confirmación de la compra.

**4.2. Escenario adicional: Validación de campos obligatorios**

Archivo: B`validacion_Form.feature`

Este escenario corresponde a una prueba negativa que verifica el comportamiento del formulario cuando no se completan dos campos obligatorios.

Validaciones realizadas:

- Agregar dos productos al carrito.
- Abrir el formulario de compra.
- Dejar vacíos los campos Nombre y Tarjeta de crédito.
- Completar los demás campos del formulario.
- Intentar realizar la compra.
- Verificar que el sistema impida la operación y muestre el mensaje de validación correspondiente.

**4.3. Escenario adicional: Comportamiento de compra con carrito vacío**

Archivo: `carrito_Vacio.feature`

Este escenario permite identificar y documentar un posible defecto funcional relacionado con la compra cuando no existen productos en el carrito.

Validaciones realizadas:

- Acceder al carrito sin agregar productos.
- Comprobar que el carrito se encuentre vacío.
- Intentar abrir el formulario Place Order.
- Verificar que el formulario se abre aunque no existan productos en el carrito.

**Hallazgo:** durante la validación se observó que Demoblaze permite abrir el formulario de compra incluso cuando el carrito está vacío. Este comportamiento se documenta como un posible defecto funcional, sujeto a los requisitos esperados del sistema.

### 5. Requisitos previos

Para ejecutar el proyecto se requiere:

- Java JDK 17.
- Apache Maven 3.9.x.
- Mozilla Firefox.
- Conexión a Internet.

Verificar las instalaciones desde la terminal:

```bash
java -version
mvn -version
```

### 6. Instrucciones de ejecución

**Paso 1. Clonar el repositorio**

```bash
git clone https://github.com/KevinMaldonado99/QA-AUTOMATION-E2E-API-Devsu.git
```

**Paso 2. Ingresar al proyecto E2E**

```bash
cd QA-AUTOMATION-E2E-API-Devsu/Ejercicio-1-E2E/QA E2E DEVSU
```

**Paso 3. Ejecutar todos los escenarios automatizados**

Por defecto, el archivo `TestRunner.java` está configurado para ejecutar todos los escenarios ubicados en el directorio `features`.

Configuración:

```java
features = "src/test/resources/features",
```

Ejecutar el siguiente comando:

```bash
mvn clean verify
```

Esta configuración ejecuta los tres escenarios automatizados:

1. Compra exitosa de dos productos.
2. Validación de campos obligatorios.
3. Comportamiento de compra con carrito vacío.

**Ejecución individual del escenario principal**

Si se desea ejecutar únicamente el flujo principal de compra exitosa, abrir el archivo:

`src/test/java/runners/TestRunner.java`

Cambiar temporalmente la configuración de `@CucumberOptions`:

```java
// features = "src/test/resources/features",
features = "src/test/resources/features/Acompra.feature",
```

Guardar los cambios y ejecutar nuevamente:

```bash
mvn clean verify
```

### 7. Reportes generados

Después de la ejecución se generan los siguientes reportes:

**Serenity BDD Report**

Ubicación:

```text
target/site/serenity/index.html
```

Permite consultar los resultados de ejecución, escenarios, pasos y evidencias registradas.

**Cucumber HTML Report**

Ubicación:

```text
target/cucumber-report.html
```

Presenta los resultados de los escenarios ejecutados.

Para visualizar los reportes, abrir los archivos HTML desde un navegador.

### 8. Autor

**Kevin Maldonado**
