Feature: Automatización de Sauce Demo QA
  Como un cliente de Sauce Demo,
  Quiero poder iniciar sesión, agregar productos al carrito y completar una compra
  Para poder adquirir los productos que necesito

  Background:
    Given que el usuario navega a la página de Sauce Demo

  Scenario: Inicio de sesión con credenciales válidas
    When el usuario ingresa sus credenciales "standard_user" y "secret_sauce"
    Then el usuario accede exitosamente a la página de productos "Products"

  Scenario: Inicio de sesión con usuario bloqueado
    When el usuario ingresa sus credenciales "locked_out_user" y "secret_sauce"
    Then el sistema muestra un mensaje de error que indica que el usuario está bloqueado

  Scenario: Inicio de sesión con credenciales inválidas
    When el usuario ingresa sus credenciales "invalid_user" y "invalid_pass"
    Then el sistema indica que el usuario o contraseña no son correctos

  Scenario: Proceso completo de compra de un producto
    Given que el usuario ha iniciado sesión con "standard_user" y "secret_sauce"
    When el usuario agrega el producto "Sauce Labs Backpack" al carrito
    And el usuario visualiza el carrito de compras
    Then el producto "Sauce Labs Backpack" debe estar presente en el carrito
    And el usuario completa el proceso de compra con los datos "Antigravity", "AI", "12345"
    Then el sistema confirma la compra con el mensaje "Thank you for your order!"
