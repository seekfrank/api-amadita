package com.amadita.mock.tests;

import com.amadita.mock.config.MockServerConfig;
import com.amadita.mock.service.LoginService;
import com.amadita.mock.stubs.APIAmaditaMockStubs;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginServiceTest {

    private LoginService loginService;

    @BeforeEach
    public void setup() {
        APIAmaditaMockStubs.stubLogin();
        loginService = new LoginService();
    }

    @Test
    public void login_withValidCredentials_returns200() {
        Response response = loginService.login("testuser", "password123");

        assertThat(response.getStatusCode()).isEqualTo(200);
        assertThat(response.getBody().jsonPath().getString("token")).isEqualTo("mock-token");
    }

    @Test
    public void login_withoutAuthorizationHeader_returns401() {
        APIAmaditaMockStubs.stubUnauthorized();
        Response response = loginService.login("", "");

        assertThat(response.getStatusCode()).isEqualTo(401);
    }
}