
Feature: Validacion de compra con carrito vacio

  Scenario: Verificar que el formulario de compra se abre con el carrito vacio

    Given el usuario abre la pagina de Demoblaze
    When el usuario intenta comprar sin productos en el carrito
    Then el sistema permite abrir el formulario de compra con el carrito vacio