package com.amadita.mock.config;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

public class MockServerConfig {

    private static WireMockServer wireMockServer;

    @BeforeAll
    public static void startMockServer() {
        wireMockServer = new WireMockServer(WireMockConfiguration.wireMockConfig().dynamicPort());
        wireMockServer.start();
        ConfigManager.getInstance().setProperty("baseUrl", "http://localhost:" + wireMockServer.port());
    }

    @AfterAll
    public static void stopMockServer() {
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }

    public static WireMockServer getWireMockServer() {
        return wireMockServer;
    }
}