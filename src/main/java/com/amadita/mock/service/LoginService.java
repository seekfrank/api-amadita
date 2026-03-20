package com.amadita.mock.service;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import com.amadita.mock.config.ConfigManager;

public class LoginService {

    private final String baseUrl;

    public LoginService() {
        this.baseUrl = ConfigManager.getInstance().getProperty("baseUrl");
    }

    public Response login(String username, String password) {
        RequestSpecification request = RestAssured.given()
                .header("Content-Type", "application/json")
                .body("{"username": "" + username + "", "password": "" + password + ""}");

        return request.post(baseUrl + "/Auth/Login");
    }
}