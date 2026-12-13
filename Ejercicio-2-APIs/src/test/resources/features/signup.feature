
Feature: Registro de usuarios en la API Demoblaze

  Background:
    * url 'https://api.demoblaze.com'
    * def System = Java.type('java.lang.System')
    * def username = 'kevin_devsu_' + System.currentTimeMillis()
    * def usuario =
      """
      {
        "username": "#(username)",
        "password": "Kevin123"
      }
      """

  Scenario: Crear un nuevo usuario en Signup
    * print '========== ESCENARIO 1: REGISTRO DE NUEVO USUARIO =========='
    * print 'Usuario:', username

    Given path 'signup'
    And request usuario
    When method POST
    Then status 200

    * def respuesta = response.trim()
    * match respuesta == '""'

    * print 'Respuesta API:', respuesta
    * print 'RESULTADO: PASS - Usuario registrado correctamente'

  Scenario: Intentar crear un usuario ya existente
    * print '========== ESCENARIO 2: REGISTRO DE USUARIO DUPLICADO =========='
    * print 'Usuario:', username

    Given path 'signup'
    And request usuario
    When method POST
    Then status 200
    * def respuesta = response.trim()
    * match respuesta == '""'

    Given path 'signup'
    And request usuario
    When method POST
    Then status 200
    * match response.errorMessage == 'This user already exist.'

    * print 'Respuesta API:', response
    * print 'RESULTADO: PASS - Se detectó el usuario duplicado'
