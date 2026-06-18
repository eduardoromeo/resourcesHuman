Feature: Registro de Empleado
  Como administrador quiero registrar empleados para que se creen usuarios automáticamente

  Scenario: Registrar empleado válido
    Given no hay empleados registrados
    When registro un empleado con nombre "Luis" apellido "Martinez" y cedula "3003"
    Then el registro es exitoso y se crea el usuario "luis.martinez"
