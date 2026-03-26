package com.amadita.mock;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class APIAmaditav1MockStubs {

    public static void stubLogin(WireMockServer wireMockServer) {
        wireMockServer.stubFor(post(urlEqualTo("/Auth/Login"))
                .withRequestBody(containing("email"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(200)
                        .withBody("{\"token\":\"fake-jwt-token\"}")));

        wireMockServer.stubFor(post(urlEqualTo("/Auth/Login"))
                .withRequestBody(absent())
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(401)
                        .withBody("{\"error\":\"Unauthorized\"}")));
    }
}
