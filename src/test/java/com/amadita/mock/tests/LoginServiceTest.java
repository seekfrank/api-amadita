package com.amadita.mock.tests;

import com.amadita.mock.config.MockServerConfig;
import com.amadita.mock.stubs.APIAmaditaMockPruebaMockStubs;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class LoginServiceTest {

    @BeforeAll
    public static void setup() {
        MockServerConfig.startServer();
        RestAssured.baseURI = MockServerConfig.getBaseUrl();
        APIAmaditaMockPruebaMockStubs.stubLogin();
    }

    @Test
    public void login_withValidCredentials_returns200() {
        given()
                .contentType("application/json")
                .body("{\"email\": \"test@example.com\", \"password\": \"password123\"}")
        .when()
                .post("/Auth/Login")
        .then()
                .statusCode(200)
                .body("token", equalTo("mock-token"));
    }

    @Test
    public void login_withoutCredentials_returns401() {
        given()
                .contentType("application/json")
        .when()
                .post("/Auth/Login")
        .then()
                .statusCode(401)
                .body("error", equalTo("Unauthorized"));
    }
}
