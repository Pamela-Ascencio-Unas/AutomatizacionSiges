@Login @Invalid
Feature: Login inválido en SIGES

  Como usuario del sistema
  Quiero ver mensajes de error al ingresar credenciales inválidas
  Para asegurar que el login valida correctamente los datos

  @Id0002
  Scenario Outline: Intentar iniciar sesión con credenciales inválidas
    Given que el usuario abre la aplicación de Siges
    When ingresa el correo "<correo>" y la contraseña "<password>"
    And hace clic en el botón Iniciar
    Then debe mostrarse el mensaje de error "<mensajeEsperado>"

    Examples:
      | correo             | password | mensajeEsperado                                                                                    |
      | usuario_invalido   | calidad  | El campo Correo electrónico no es una dirección de correo electrónico válida.                      |
      | admin@plazafer.com |          | El campo Contraseña es obligatorio.                                                                |
      |                    | calidad  | El campo Correo electrónico es obligatorio.                                                        |
