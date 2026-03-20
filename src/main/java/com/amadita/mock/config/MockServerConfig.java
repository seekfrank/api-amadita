package com.amadita.mock.config;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.wiremock.WireMockServer;
import org.wiremock.core.WireMockConfiguration;

public class MockServerConfig {

    private static WireMockServer wireMockServer;

    public static String getBaseUrl() {
        return "http://localhost:" + wireMockServer.getOptions().portNumber();
    }

    @BeforeAll
    public static void startServer() {
        wireMockServer = new WireMockServer(WireMockConfiguration.wireMockConfig().dynamicPort());
        wireMockServer.start();
    }

    @AfterAll
    public static void stopServer() {
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }
}
