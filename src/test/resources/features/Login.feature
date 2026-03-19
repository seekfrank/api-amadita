Feature: Login API

  @smoke @happy-path @api @post @p1
  Scenario: Login with valid credentials
    Given the user has valid credentials
    When the user sends a POST request to "/Auth/Login"
    Then the response status should be 200

  @negative @api @post @p1
  Scenario: Login with invalid credentials
    Given the user has invalid credentials
    When the user sends a POST request to "/Auth/Login"
    Then the response status should be 401
