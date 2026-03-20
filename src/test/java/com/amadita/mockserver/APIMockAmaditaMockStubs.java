package com.amadita.mockserver;

import org.mockserver.integration.ClientAndServer;
import org.mockserver.model.HttpRequest;
import org.mockserver.model.HttpResponse;

public class APIMockAmaditaMockStubs {

    public static void stubLogin(ClientAndServer mockServer) {
        mockServer.when(
                HttpRequest.request()
                        .withMethod("POST")
                        .withPath("/Auth/Login")
        ).respond(
                HttpResponse.response()
                        .withStatusCode(200)
                        .withBody("{ \"token\": \"mock-token\" }")
        );
    }

    public static void stubUnauthorized(ClientAndServer mockServer) {
        mockServer.when(
                HttpRequest.request()
                        .withMethod("POST")
                        .withPath("/Auth/Login")
                        .withHeader("Authorization", "")
        ).respond(
                HttpResponse.response()
                        .withStatusCode(401)
                        .withBody("{ \"error\": \"Unauthorized\" }")
        );
    }
}