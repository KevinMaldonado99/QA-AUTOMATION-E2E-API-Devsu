
Feature: Login de usuarios en la API Demoblaze

  Background:
    * url 'https://api.demoblaze.com'

  Scenario: Login con credenciales correctas
    * print '========== ESCENARIO 3: LOGIN CON CREDENCIALES CORRECTAS =========='

    * def System = Java.type('java.lang.System')
    * def username = 'kevin_login_' + System.currentTimeMillis()
    * def password = 'Kevin123'

    # Registrar un usuario nuevo
    Given path 'signup'
    And request
      """
      {
        "username": "#(username)",
        "password": "#(password)"
      }
      """
    When method POST
    Then status 200
    And match response.trim() == '""'

    * print 'Usuario registrado:', username

    # Iniciar sesión con credenciales correctas
    Given path 'login'
    And request
      """
      {
        "username": "#(username)",
        "password": "#(password)"
      }
      """
    When method POST
    Then status 200
    And match response contains 'Auth_token:'

    * print 'Respuesta API:', response
    * print 'RESULTADO: PASS - Inicio de sesión exitoso'


  Scenario: Login con contraseña incorrecta
    * print '========== ESCENARIO 4: LOGIN CON CONTRASEÑA INCORRECTA =========='

    * def System = Java.type('java.lang.System')
    * def username = 'kevin_login_incorrecto_' + System.currentTimeMillis()
    * def password = 'Kevin123'

    #para probar con contrase;a incorrecta.
    * def passwordIncorrecta = 'Kevin33333'

    # Registrar un usuario válido
    Given path 'signup'
    And request
      """
      {
        "username": "#(username)",
        "password": "#(password)"
      }
      """
    When method POST
    Then status 200
    And match response.trim() == '""'

    * print 'Usuario registrado:', username
    * print 'Contraseña incorrecta utilizada:', passwordIncorrecta

    # Intentar iniciar sesión con contraseña incorrecta
    Given path 'login'
    And request
      """
      {
        "username": "#(username)",
        "password": "#(passwordIncorrecta)"
      }
      """
    When method POST
    Then status 200
    And match response.errorMessage == 'Wrong password.'

    * print 'Respuesta API:', response
    * print 'RESULTADO: PASS - Se rechazó la contraseña incorrecta'
