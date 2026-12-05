# Pregunta 3: Pago de servicios (Bill Pay)

@pagos
Feature: Pago de servicios con Bill Pay

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @regresion
  Scenario Outline: Pago exitoso al beneficiario <beneficiario>
    When paga "<monto>" dólares al siguiente beneficiario
      | nombre        | <beneficiario> |
      | direccion     | Av. Larco 123  |
      | ciudad        | Trujillo       |
      | estado        | La Libertad    |
      | codigo postal | 13001          |
      | telefono      | 944123456      |
      | cuenta        | 12345          |
      | verificacion  | 12345          |
    Then debería ver el título "Bill Payment Complete"
    And debería ver la confirmación del pago a "<beneficiario>" por "<monto>" dólares desde su cuenta principal

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones
  Scenario: Las cuentas del beneficiario no coinciden
    When paga "30" dólares al siguiente beneficiario
      | nombre        | Sedapal        |
      | direccion     | Av. Larco 123  |
      | ciudad        | Trujillo       |
      | estado        | La Libertad    |
      | codigo postal | 13001          |
      | telefono      | 944123456      |
      | cuenta        | 12345          |
      | verificacion  | 54321          |
    Then debería ver el error de pago "The account numbers do not match."
