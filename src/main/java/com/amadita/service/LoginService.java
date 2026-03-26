package com.amadita.service;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class LoginService {

    private final String baseUrl;

    public LoginService(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Response login(String email, String password) {
        return given()
                .header("Content-Type", "application/json")
                .body(String.format("{\"email\":\"%s\",\"password\":\"%s\"}", email, password))
                .post(baseUrl + "/Auth/Login");
    }
}
