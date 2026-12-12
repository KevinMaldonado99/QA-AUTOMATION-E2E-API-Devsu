
Feature: Validaciones del formulario de compra en Demoblaze

  Scenario: Impedir la compra de dos productos cuando faltan los campos obligatorios

    Given el usuario abre la pagina de Demoblaze
    When el usuario agrega "Samsung galaxy s6" y "Nokia lumia 1520" al carrito
    And el carrito contiene los dos productos
    And el usuario intenta completar la compra sin nombre ni tarjeta
    Then el sistema deberia impedir la compra por campos obligatorios
