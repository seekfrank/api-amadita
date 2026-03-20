package com.amadita.mock.service;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.amadita.mock.config.ConfigManager;

public class AuthService {

    private final String baseUrl;

    public AuthService() {
        ConfigManager config = ConfigManager.getInstance();
        this.baseUrl = config.getProperty("baseUrl") + ":" + config.getProperty("port");
    }

    public Response login(String username, String password) {
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .body("{"username":"" + username + "","password":"" + password + ""}")
                .post(baseUrl + "/Auth/Login");
    }
}