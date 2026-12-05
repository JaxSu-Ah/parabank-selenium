@registro
Feature: Registro de nuevos clientes en ParaBank
  Como visitante de la banca en línea
  Quiero registrarme como cliente nuevo
  Para acceder a los servicios de ParaBank

  Background:
    Given que Ana está en la página principal de ParaBank
    And elige la opción de registrarse

  @smoke @regresion
  Scenario: Registro exitoso de un cliente nuevo
    When completa el formulario de registro con los siguientes datos
      | nombre        | Ana            |
      | apellido      | Quispe         |
      | direccion     | Av. Larco 123  |
      | ciudad        | Trujillo       |
      | estado        | La Libertad    |
      | codigo postal | 13001          |
      | telefono      | 944123456      |
      | ssn           | 123-45-6789    |
      | clave         | Clave123       |
      | confirmacion  | Clave123       |
    Then debería ver el título de bienvenida con su usuario
    And debería ver la confirmación "Your account was created successfully. You are now logged in."

  @regresion @validaciones
  Scenario Outline: Validación del formulario de registro - <caso>
    When completa el formulario de registro con los siguientes datos
      | nombre        | <nombre>       |
      | apellido      | Quispe         |
      | direccion     | Av. Larco 123  |
      | ciudad        | Trujillo       |
      | estado        | La Libertad    |
      | codigo postal | 13001          |
      | telefono      | 944123456      |
      | ssn           | <ssn>          |
      | clave         | Clave123       |
      | confirmacion  | <confirmacion> |
    Then debería ver el error de registro "<mensaje>"

    Examples:
      | caso                    | nombre | ssn         | confirmacion | mensaje                             |
      | nombre vacío            |        | 123-45-6789 | Clave123     | First name is required.             |
      | SSN vacío               | Ana    |             | Clave123     | Social Security Number is required. |
      | contraseñas diferentes  | Ana    | 123-45-6789 | Otra4567     | Passwords did not match.            |
