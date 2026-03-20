package com.amadita.mockserver;

import org.mockserver.integration.ClientAndServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

public class MockServerConfig {

    private static ClientAndServer mockServer;
    public static int port;

    @BeforeAll
    public static void startMockServer() {
        mockServer = ClientAndServer.startClientAndServer(0);
        port = mockServer.getLocalPort();
        System.setProperty("mockserver.port", String.valueOf(port));
    }

    @AfterAll
    public static void stopMockServer() {
        mockServer.stop();
    }

    public static ClientAndServer getMockServer() {
        return mockServer;
    }
}