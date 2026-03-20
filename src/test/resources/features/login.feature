Feature: Login Service

  @smoke @happy-path @api @post @p1
  Scenario: Successful login
    Given the mock server is running
    When I send a POST request to "/Auth/Login" with valid credentials
    Then the response status should be 200
    And the response body should contain a valid token

  @negative @api @post @p1
  Scenario: Unauthorized login
    Given the mock server is running
    When I send a POST request to "/Auth/Login" without credentials
    Then the response status should be 401
    And the response body should contain an error message