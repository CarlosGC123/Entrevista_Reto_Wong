Feature: Google Messages

  Background:
    Given usuario ingresa a la pagina de "Google Messages"
    Then valido la carga correcta de la pagina de Google Messages

  @ENVIO_MENSAJES_SMS_CP001
  Scenario Outline: Usuario envia un mensaje a traves de Google Messages
    When presiono el boton Iniciar Chat
    And escribo el numero de destinatario "<Telefono>"
    And selecciono el numero de contacto
    Then valido la carga del contenedor del mensaje
    When escribo el mensaje de texto "<Mensaje>"
    And envio el mensaje
    Then valido el envio correcto del mensaje

    Examples:
      | Telefono  | Mensaje                       |
      | 987807442 | Hola Pablito este es una demo |

  @ENVIO_MENSAJES_SMS_MASIVOS
  Scenario Outline: Usuario envia un mensaje a traves de Google Messages
    When envio los mensajes de texto
      | Telefono  | Mensaje                              |
      | 987807442 | Hola este es un mensaje automatizado |
      | 984116698 | Hola este es un mensaje automatizado |
      | 987807442 | Hola este es un mensaje automatizado |
      | 987807442 | Hola este es un mensaje automatizado |
      | 984116698 | Hola este es un mensaje automatizado |
      | 987807442 | ola este es un mensaje automatizado  |
      | 987807442 | Hola este es un mensaje automatizado |
      | 984116698 | Hola este es un mensaje automatizado |
      | 987807442 | ola este es un mensaje automatizado  |
    Examples:
      | Telefono  | Mensaje                       |
      | 987807442 | Hola Pablito este es una demo |




