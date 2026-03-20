package com.amadita.mock;

import com.github.tomakehurst.wiremock.client.WireMock;

public class APIMockAmaditaMockStubs {

    public static void stubLogin(WireMock wireMock) {
        wireMock.stubFor(WireMock.post(WireMock.urlPathEqualTo("/Auth/Login"))
                .willReturn(WireMock.aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{ \"token\": \"mock-token\" }")));
    }

    public static void stubUnauthorized(WireMock wireMock) {
        wireMock.stubFor(WireMock.post(WireMock.urlPathEqualTo("/Auth/Login"))
                .willReturn(WireMock.aResponse()
                        .withStatus(401)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{ \"error\": \"Unauthorized\" }")));
    }
}