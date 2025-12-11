Feature: Practice Form
  Como usuario del formulario
  Quiero completar el Practice Form
  Para validar el registro de datos


  # Escenario 1
  Scenario: Registro exitoso con campos obligatorios
    Given que el usuario abre el formulario de práctica
    When completa el campo First Name con "Jua"
    And completa el campo Last Name con "Gonzalez"
    And completa el campo Gender con "Male"
    And completa el campo Mobile Number con "9876543210"
    And hace clic en Submit
    Then el formulario debe mostrar el mensaje de registro exitoso


  # Escenario 2
  Scenario: Registro con campos adicionales
    Given que el usuario abre el formulario de práctica
    When completa el campo First Name con "Mari"
    And completa el campo Last Name con "Lope"
    And completa el campo Email con "mari.lopez@test.com"
    And completa el campo Gender con "Female"
    And completa el campo Mobile Number con "9998887766"
    And selecciona el hobbie "Sports"
    And completa el campo Current Address con "Av. Los Robles 123"
    And hace clic en Submit
    Then el formulario debe mostrar el mensaje de registro exitoso


  # Escenario 3
  Scenario: Validación de formulario incompleto
    Given que el usuario abre el formulario de práctica
    When completa el campo First Name con "Lui"
    And hace clic en Submit
