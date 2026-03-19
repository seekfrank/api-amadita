package com.amadita.tests;

import com.amadita.service.LoginService;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginTests {

    private final LoginService loginService = new LoginService();

    @Test
    public void login_withValidCredentials_returns200() {
        Response response = loginService.login("validUser", "validPassword");
        assertThat(response.statusCode()).isEqualTo(200);
    }

    @Test
    public void login_withInvalidCredentials_returns401() {
        Response response = loginService.login("invalidUser", "invalidPassword");
        assertThat(response.statusCode()).isEqualTo(401);
    }
}
