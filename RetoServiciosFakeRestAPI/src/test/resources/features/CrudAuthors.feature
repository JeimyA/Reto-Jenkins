Feature: Crud de Authors

  Scenario: Crear, consultar, actualizar y eliminar un autor
    Given que el usuario esta registrado en el sistema
    When el usuario crea un nuevo autor en "/api/v1/Authors" con los  siguientes datos:
      | id  | idBook | firstName | lastName  |
      | 702 | 35     | prueba    | servicios |
    Then el usuario verifica que el  autor fue creado correctamente con un codigo de estado 200
    When el usuario realiza una consulta de un autor a "/api/v1/Authors/50"

