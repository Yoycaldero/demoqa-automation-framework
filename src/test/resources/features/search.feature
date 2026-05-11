Feature: Búsqueda de Libros

  Scenario: Buscar libro existente
    Given el usuario se encuentra en la página Book Store
    When el usuario busca "Git Pocket Guide"
    Then el sistema debe mostrar el libro

  Scenario: Buscar libro inexistente
    Given el usuario se encuentra en la página Book Store
    When el usuario busca "ABCDEFG123456"
    Then el sistema no debe mostrar resultados