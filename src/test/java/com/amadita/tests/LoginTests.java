package com.amadita.tests;

import com.amadita.mock.MockServerConfig;
import com.amadita.mock.APIMockAmaditaMockStubs;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginTests extends MockServerConfig {

    @BeforeAll
    public static void setupStubs() {
        APIMockAmaditaMockStubs.stubLogin();
        APIMockAmaditaMockStubs.stubUnauthorized();
    }

    @Test
    public void login_withValidCredentials_returns200() {
        Response response = RestAssured.given()
                .baseUri(System.getProperty("base.url"))
                .post("/Auth/Login");

        assertThat(response.getStatusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getString("token")).isEqualTo("mock-token");
    }

    @Test
    public void login_withoutCredentials_returns401() {
        Response response = RestAssured.given()
                .baseUri(System.getProperty("base.url"))
                .post("/Auth/Login");

        assertThat(response.getStatusCode()).isEqualTo(401);
        assertThat(response.jsonPath().getString("error")).isEqualTo("Unauthorized");
    }
}
