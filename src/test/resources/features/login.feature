Feature: Funcionalidad de Login

  Scenario: Login exitoso
    Given el usuario se encuentra en la página de login
    When el usuario ingresa credenciales válidas
    Then el usuario debe ser redirigido al perfil

  Scenario: Login inválido
    Given el usuario se encuentra en la página de login
    When el usuario ingresa credenciales inválidas
    Then el sistema debe mostrar error de autenticación