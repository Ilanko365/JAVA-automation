@api
Feature: JSONPlaceholder REST API Automation

  Background:
    Given the JSONPlaceholder API client is initialized

  @smoke @regression
  Scenario: GET all posts
    When a GET request is sent to fetch all posts
    Then the API response status code should be 200
    And the response should contain a non-empty list of posts
    And the response body should not be empty

  @smoke @regression
  Scenario: GET a post by ID
    When a GET request is sent to fetch post with ID 1
    Then the API response status code should be 200
    And the response field "id" should equal 1
    And the response field "userId" should equal 1
    And the response body should not be empty

  @regression
  Scenario: POST a new post
    When a POST request is sent to create a post with title "Hybrid Framework", body "RestAssured BDD Test", and userId 1
    Then the API response status code should be 201
    And the response field "title" should equal "Hybrid Framework"
    And the response field "body" should equal "RestAssured BDD Test"
    And the response field "userId" should equal 1
    And the response body should not be empty

