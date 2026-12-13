# CONCLUSIONES
## Ejercicio 2 - Automatización de pruebas API con Karate

Durante el desarrollo de este ejercicio implementé pruebas automatizadas para los servicios de registro (Signup) e inicio de sesión (Login) de la API de Demoblaze, utilizando el framework Karate integrado con Maven y Java 17.

Para validar el comportamiento de los servicios definí cuatro escenarios de prueba que permitieron comprobar tanto casos positivos como negativos: la creación de un nuevo usuario, el intento de registro de un usuario ya existente, el inicio de sesión con credenciales correctas y el intento de inicio de sesión con una contraseña incorrecta.

Para la generación de los datos de prueba utilicé usuarios dinámicos mediante `System.currentTimeMillis()`, lo que permitió crear nombres de usuario diferentes en cada ejecución y evitar conflictos con registros anteriores. Además, en las pruebas de inicio de sesión registré previamente un usuario válido para comprobar de manera específica el comportamiento de la autenticación con credenciales correctas e incorrectas.

Durante las pruebas también pude observar que la API de Demoblaze devuelve un código de estado HTTP 200 incluso cuando ocurre un error funcional, como al intentar registrar un usuario existente o iniciar sesión con una contraseña incorrecta. Por esta razón, fue necesario validar también el contenido del cuerpo de las respuestas para comprobar que los mensajes devueltos correspondieran con los resultados esperados.

Finalmente, ejecuté los cuatro escenarios mediante Maven y obtuve resultados satisfactorios, con cuatro pruebas aprobadas, cero fallidas y cero errores. Asimismo, Karate generó reportes HTML que permiten visualizar los pasos ejecutados, las solicitudes enviadas y las respuestas recibidas durante las pruebas.

En conclusión, las pruebas implementadas permitieron validar el comportamiento de los servicios de registro y autenticación de la API de Demoblaze, comprobando la creación de usuarios, la detección de registros duplicados y el funcionamiento del inicio de sesión ante credenciales correctas e incorrectas. Las validaciones realizadas permitieron verificar que cada servicio devolviera las respuestas esperadas para los diferentes escenarios planteados. 

 :) !!