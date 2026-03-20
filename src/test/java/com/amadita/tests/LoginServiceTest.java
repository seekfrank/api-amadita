package com.amadita.tests;

import com.amadita.mock.MockServerConfig;
import com.amadita.mock.APIMockAmaditaMockStubs;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class LoginServiceTest {

    @BeforeAll
    public static void setup() {
        MockServerConfig.startServer();
        RestAssured.baseURI = "http://localhost:" + System.getProperty("mock.server.port");
        APIMockAmaditaMockStubs.stubLogin(MockServerConfig.getWireMockServer());
        APIMockAmaditaMockStubs.stubUnauthorized(MockServerConfig.getWireMockServer());
    }

    @Test
    public void postAuthLogin_validCredentials_returns200() {
        given()
            .header("Content-Type", "application/json")
            .body("{ \"username\": \"testuser\", \"password\": \"password123\" }")
        .when()
            .post("/Auth/Login")
        .then()
            .statusCode(200)
            .body("token", equalTo("mock-token"));
    }

    @Test
    public void postAuthLogin_missingCredentials_returns401() {
        given()
            .header("Content-Type", "application/json")
        .when()
            .post("/Auth/Login")
        .then()
            .statusCode(401)
            .body("error", equalTo("Unauthorized"));
    }
}