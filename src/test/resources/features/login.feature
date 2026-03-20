Feature: Login Service

  @smoke @happy-path @api @post @p1
  Scenario: Successful login returns 200 with token
    Given the mock server is running
    And the login endpoint is stubbed for success
    When the client sends a POST request to "/Auth/Login" with valid credentials
    Then the response status is 200
    And the response body contains a token

  @negative @api @post @p1
  Scenario: Login without authorization returns 401
    Given the mock server is running
    And the login endpoint is stubbed for unauthorized
    When the client sends a POST request to "/Auth/Login" without authorization header
    Then the response status is 401
    And the response body contains an error message "Unauthorized"