package com.amadita.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import com.amadita.mockserver.MockServerConfig;
import com.amadita.mockserver.APIMockAmaditaMockStubs;

public class LoginSteps {

    private Response response;

    @Given("the mock server is running")
    public void theMockServerIsRunning() {
        MockServerConfig.startMockServer();
    }

    @Given("the login endpoint is stubbed for success")
    public void theLoginEndpointIsStubbedForSuccess() {
        APIMockAmaditaMockStubs.stubLogin(MockServerConfig.getMockServer());
    }

    @Given("the login endpoint is stubbed for unauthorized")
    public void theLoginEndpointIsStubbedForUnauthorized() {
        APIMockAmaditaMockStubs.stubUnauthorized(MockServerConfig.getMockServer());
    }

    @When("the client sends a POST request to \"/Auth/Login\" with valid credentials")
    public void theClientSendsPostRequestWithValidCredentials() {
        response = RestAssured.given()
                .baseUri("http://localhost:" + MockServerConfig.port)
                .basePath("/Auth/Login")
                .body("{ \"username\": \"testuser\", \"password\": \"testpass\" }")
                .post();
    }

    @When("the client sends a POST request to \"/Auth/Login\" without authorization header")
    public void theClientSendsPostRequestWithoutAuthorizationHeader() {
        response = RestAssured.given()
                .baseUri("http://localhost:" + MockServerConfig.port)
                .basePath("/Auth/Login")
                .post();
    }

    @Then("the response status is {int}")
    public void theResponseStatusIs(int statusCode) {
        Assertions.assertEquals(statusCode, response.getStatusCode(), "Unexpected status code");
    }

    @Then("the response body contains a token")
    public void theResponseBodyContainsAToken() {
        Assertions.assertTrue(response.getBody().asString().contains("token"), "Token not found in response");
    }

    @Then("the response body contains an error message \"{string}\"")
    public void theResponseBodyContainsAnErrorMessage(String errorMessage) {
        Assertions.assertTrue(response.getBody().asString().contains(errorMessage), "Error message not found in response");
    }
}