Feature: Login Service

  @smoke @happy-path @api @post @p1
  Scenario: Successful login returns 200 and token
    Given the mock server is running
    When the client sends a POST request to "/Auth/Login" with valid credentials
    Then the response status should be 200
    And the response body should contain a token

  @negative @api @post @p1
  Scenario: Login without credentials returns 401
    Given the mock server is running
    When the client sends a POST request to "/Auth/Login" without credentials
    Then the response status should be 401
    And the response body should contain an error message
