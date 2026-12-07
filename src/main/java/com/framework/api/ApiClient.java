package com.framework.api;

import com.framework.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiClient {

    private final RequestSpecification baseSpec;

    public ApiClient() {
        RestAssured.baseURI = ConfigReader.get("api.base.url");
        this.baseSpec = RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    public Response getAllPosts() {
        return RestAssured.given(baseSpec)
                .when()
                .get(ApiEndpoints.POSTS)
                .then()
                .extract()
                .response();
    }

    public Response getPostById(int id) {
        return RestAssured.given(baseSpec)
                .pathParam("id", id)
                .when()
                .get(ApiEndpoints.POST_BY_ID)
                .then()
                .extract()
                .response();
    }

    public Response createPost(String title, String body, int userId) {
        String payload = String.format(
                "{\"title\":\"%s\",\"body\":\"%s\",\"userId\":%d}",
                title, body, userId
        );
        return RestAssured.given(baseSpec)
                .body(payload)
                .when()
                .post(ApiEndpoints.POSTS)
                .then()
                .extract()
                .response();
    }
}

