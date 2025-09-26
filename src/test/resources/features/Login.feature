Feature: Login Wong

  @LOGIN
  Scenario: Usuario ingresa correctamente a la pagina de Wong
    Given usuario ingresa a la pagina de Wong
    Then valido la carga correcta de la pagina

  @LOGIN_COMO_USUARIO
  Scenario Outline: Usuario inicia sesion como usuario
    Given usuario ingresa a la pagina de Wong
    Then valido la carga correcta de la pagina
    When presiono el boton de mi cuenta
    And escribo mi correo "<Correo>"
    And escribo mi password

    Examples:
      | Correo                |
      | pablo_csp@hotmail.com |


