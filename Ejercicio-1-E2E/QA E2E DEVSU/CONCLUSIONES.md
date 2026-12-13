# CONCLUSIONES DE LA PRUEBA AUTOMATIZADA

## 1. Introducción

Durante el desarrollo y ejecución de las pruebas automatizadas sobre la página web Demoblaze, implementé la validación del flujo de compra de productos utilizando Java, Serenity BDD, Cucumber, Selenium WebDriver y el patrón Screenplay.

El objetivo principal fue comprobar que el proceso de selección de productos, agregado al carrito y finalización de la compra funcionara correctamente dentro de la aplicación.

Adicionalmente, incorporé dos escenarios complementarios para validar el comportamiento del formulario de compra ante condiciones negativas e identificar posibles defectos funcionales.

## 2. Observaciones durante las pruebas

Durante la ejecución del escenario principal pude comprobar que el flujo de compra funciona correctamente. Fue posible navegar por el catálogo de productos, seleccionar productos específicos, agregarlos al carrito y completar la compra mediante el formulario de pago.

Para el escenario principal se utilizaron los productos Samsung Galaxy S6 y Nokia Lumia 1520, verificando sus precios individuales de 360 y 820, respectivamente, y un total de compra de 1180.

Al finalizar la compra, observé que el sistema genera un mensaje de confirmación que contiene información relevante de la transacción, como el identificador de compra, el monto total, los datos del cliente y la fecha de la operación. Esta información fue recuperada durante la automatización y utilizada para comprobar que el proceso se completó correctamente.

También se incorporaron pausas breves para facilitar la visualización de los datos ingresados en el formulario y del resumen final de compra durante la demostración.

## 3. Escenarios complementarios y hallazgos

Además del flujo principal solicitado, implementé dos escenarios adicionales para ampliar la cobertura de las pruebas funcionales.

### 3.1. Validación de campos obligatorios

Se realizó una prueba negativa dejando vacíos los campos Nombre y Tarjeta de crédito, mientras que los demás campos del formulario fueron completados correctamente.

Al intentar finalizar la compra, la plataforma mostró el siguiente mensaje:

"Please fill out Name and Creditcard."

**Resultado:** el sistema impidió continuar con la compra y presentó el mensaje de validación esperado. Se comprobó el comportamiento de los campos obligatorios ante esta condición.

### 3.2. Comportamiento de compra con carrito vacío

Se evaluó el comportamiento de la aplicación cuando el usuario intenta realizar una compra sin haber agregado productos al carrito.

Durante la automatización se comprobó que el carrito permanece vacío y que, aun así, es posible abrir el formulario Place Order.

Adicionalmente, durante una comprobación manual se observó que la plataforma permite completar una compra con un importe de 0 USD.

**Hallazgo:** este comportamiento podría representar un defecto funcional, ya que permite continuar con el proceso de compra sin productos en el carrito. Se considera un hallazgo que debe evaluarse frente al comportamiento esperado del sistema.

## 4. Errores encontrados y soluciones implementadas

Durante la implementación de la automatización se presentaron algunos inconvenientes relacionados principalmente con la sincronización de los elementos de la página.

Uno de los problemas identificados fue que, en determinadas ocasiones, los elementos todavía no estaban disponibles cuando el script intentaba interactuar con ellos. Para solucionar este inconveniente implementé esperas explícitas mediante Serenity BDD y Selenium WebDriver, utilizando condiciones de visibilidad antes de realizar determinadas acciones.

También se ajustó la sincronización durante el proceso de agregado de productos al carrito, esperando que la opción "Add to cart" estuviera disponible antes de ejecutar el clic correspondiente.

Otro aspecto importante fue la validación de los productos dentro del carrito. Para ello se utilizaron localizadores que permiten identificar los productos por su nombre y comprobar la cantidad de elementos, los precios individuales y el total de la compra.

Estas modificaciones permitieron mejorar la estabilidad de las pruebas y reducir los problemas ocasionados por la carga dinámica de los elementos de la página.

Durante algunas ejecuciones también aparecieron mensajes de advertencia en la consola de Firefox relacionados con componentes internos del navegador. Sin embargo, estos mensajes no impidieron la ejecución ni afectaron los resultados funcionales de los escenarios.

## 5. Consideraciones técnicas y buenas prácticas aplicadas

Durante el desarrollo consideré importante mantener una estructura organizada y separar las responsabilidades de los diferentes componentes del proyecto.

Para ello se aplicaron las siguientes prácticas:

- **Patrón Screenplay:** separación de las acciones y responsabilidades del actor mediante tareas.
- **BDD con Cucumber:** definición de escenarios utilizando lenguaje Gherkin, facilitando la comprensión de los casos de prueba.
- **Selenium WebDriver:** interacción automatizada con los elementos de la interfaz web.
- **Localizadores reutilizables:** centralización de los elementos de la interfaz en la clase correspondiente.
- **Esperas explícitas:** sincronización de las acciones con la disponibilidad de los elementos.
- **Aserciones:** comprobación de productos, precios, totales, campos obligatorios y mensajes del sistema.
- **Reportes Serenity BDD y Cucumber:** generación de reportes para consultar los resultados y evidencias de ejecución.

Además, se mantuvo una configuración que permite ejecutar individualmente el escenario principal o todos los escenarios automatizados desde el TestRunner.

## 6. Conclusión final

En conclusión, el desarrollo permitió implementar y ejecutar satisfactoriamente la automatización del flujo principal de compra de productos en Demoblaze, cumpliendo con el objetivo establecido para el ejercicio de automatización E2E.

Las pruebas complementarias permitieron ampliar la cobertura funcional mediante la validación de campos obligatorios y la identificación de un posible defecto relacionado con las compras realizadas con el carrito vacío.

Durante el proceso también se aplicaron conceptos importantes de automatización de pruebas, como el patrón Screenplay, la separación de responsabilidades, las esperas explícitas, las aserciones y la generación de reportes.

Finalmente, la implementación permitió obtener una solución organizada y reutilizable, que facilita la ejecución de pruebas funcionales y su ampliación para futuras validaciones de regresión.

## 7. Autor

Kevin Maldonado
