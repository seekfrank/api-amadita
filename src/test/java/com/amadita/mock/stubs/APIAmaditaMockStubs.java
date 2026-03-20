package com.amadita.mock.stubs;

import com.github.tomakehurst.wiremock.client.WireMock;

public class APIAmaditaMockStubs {

    public static void stubLogin() {
        WireMock.stubFor(WireMock.post(WireMock.urlEqualTo("/Auth/Login"))
                .willReturn(WireMock.aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"token\": \"mock-token\"}")
                        .withStatus(200)));
    }

    public static void stubUnauthorized() {
        WireMock.stubFor(WireMock.post(WireMock.urlEqualTo("/Auth/Login"))
                .willReturn(WireMock.aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withStatus(401)));
    }
}