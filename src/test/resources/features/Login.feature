@Login
Feature:Login

  @loginexitoso @TEST-1001
  Scenario: Login exitoso

    Given como usuario ingreso a la home
    And quiero loguearme en mi cuenta
    When cuando introduzco los datos validos
    Then visualizo que ingrese a mi cuenta

  @loginincorrecto @TEST-1002
  Scenario: Login incorrecto

    Given como usuario ingreso a la home
    And quiero loguearme en mi cuenta
    When cuando introduzco los datos invalidos
    Then visualizo mensaje de error de ingreso