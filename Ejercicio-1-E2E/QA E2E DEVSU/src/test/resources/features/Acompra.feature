Feature: Compra de productos en la pagina web Demoblaze

  Scenario: Comprar dos productos correctamente

    Given el usuario abre la pagina de Demoblaze
    When el usuario agrega "Samsung galaxy s6" y "Nokia lumia 1520" al carrito
    And el carrito contiene los dos productos
    And el usuario completa la compra
    Then la compra deberia ser exitosa