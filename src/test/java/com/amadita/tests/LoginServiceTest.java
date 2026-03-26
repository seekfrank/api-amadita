package com.amadita.tests;

import com.amadita.mock.MockServerConfig;
import com.amadita.mock.APIAmaditav1MockStubs;
import com.amadita.service.LoginService;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginServiceTest {

    private static LoginService loginService;

    @BeforeAll
    public static void setup() {
        MockServerConfig.startMockServer();
        String baseUrl = "http://localhost:" + System.getProperty("mock.server.port");
        loginService = new LoginService(baseUrl);
        APIAmaditav1MockStubs.stubLogin(MockServerConfig.getWireMockServer());
    }

    @Test
    public void login_withValidCredentials_returns200() {
        Response response = loginService.login("test@example.com", "password123");
        assertThat(response.getStatusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getString("token")).isEqualTo("fake-jwt-token");
    }

    @Test
    public void login_withoutCredentials_returns401() {
        Response response = loginService.login("", "");
        assertThat(response.getStatusCode()).isEqualTo(401);
        assertThat(response.jsonPath().getString("error")).isEqualTo("Unauthorized");
    }
}
