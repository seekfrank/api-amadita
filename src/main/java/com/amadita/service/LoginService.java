package com.amadita.service;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.amadita.config.ConfigManager;

public class LoginService {

    private final String baseUrl;

    public LoginService() {
        this.baseUrl = ConfigManager.getInstance().getProperty("baseUrl");
    }

    public Response login(String username, String password) {
        return RestAssured.given()
                .baseUri(baseUrl)
                .queryParam("encrypted", true)
                .body("{"username":"" + username + "","password":"" + password + ""}")
                .post("/Auth/Login");
    }
}
