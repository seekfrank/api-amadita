package com.amadita.mock.stubs;

import static org.wiremock.client.WireMock.*;

public class APIAmaditaMockPruebaMockStubs {

    public static void stubLogin() {
        stubFor(post(urlPathEqualTo("/Auth/Login"))
                .withRequestBody(containing("email"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"token\": \"mock-token\"}")));

        stubFor(post(urlPathEqualTo("/Auth/Login"))
                .withRequestBody(absent())
                .willReturn(aResponse()
                        .withStatus(401)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"error\": \"Unauthorized\"}")));
    }
}
