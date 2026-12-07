package com.framework.stepdefinitions;

import com.framework.api.ApiClient;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.List;

public class ApiSteps {

    private ApiClient apiClient;
    private Response response;

    @Given("the JSONPlaceholder API client is initialized")
    public void theJsonPlaceholderApiClientIsInitialized() {
        apiClient = new ApiClient();
    }

    @When("a GET request is sent to fetch all posts")
    public void aGetRequestIsSentToFetchAllPosts() {
        response = apiClient.getAllPosts();
    }

    @When("a GET request is sent to fetch post with ID {int}")
    public void aGetRequestIsSentToFetchPostWithId(int id) {
        response = apiClient.getPostById(id);
    }

    @When("a POST request is sent to create a post with title {string}, body {string}, and userId {int}")
    public void aPostRequestIsSentToCreateAPost(String title, String body, int userId) {
        response = apiClient.createPost(title, body, userId);
    }

    @Then("the API response status code should be {int}")
    public void theApiResponseStatusCodeShouldBe(int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "HTTP status code mismatch");
    }

    @Then("the response should contain a non-empty list of posts")
    public void theResponseShouldContainANonEmptyListOfPosts() {
        List<Object> posts = response.jsonPath().getList("$");
        Assert.assertNotNull(posts, "Posts list should not be null");
        Assert.assertFalse(posts.isEmpty(), "Posts list should not be empty");
    }

    @Then("the response field {string} should equal {int}")
    public void theResponseFieldShouldEqualInt(String field, int expectedValue) {
        int actualValue = response.jsonPath().getInt(field);
        Assert.assertEquals(actualValue, expectedValue, "Mismatch for field: " + field);
    }

    @Then("the response field {string} should equal {string}")
    public void theResponseFieldShouldEqualString(String field, String expectedValue) {
        String actualValue = response.jsonPath().getString(field);
        Assert.assertEquals(actualValue, expectedValue, "Mismatch for field: " + field);
    }

    @Then("the response body should not be empty")
    public void theResponseBodyShouldNotBeEmpty() {
        String body = response.getBody().asString();
        Assert.assertNotNull(body);
        Assert.assertFalse(body.isBlank(), "Response body should not be blank");
    }
}

