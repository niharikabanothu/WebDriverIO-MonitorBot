package com.monitorbot.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

public class ApiClient {
    private String authToken;

    public ApiClient(String baseUrl) {
        RestAssured.baseURI = baseUrl;
    }

    public void setAuthToken(String token) { this.authToken = token; }

    private RequestSpecification request() {
        RequestSpecification spec = given().contentType("application/json");
        if (authToken != null) spec = spec.header("Authorization", "Bearer " + authToken);
        return spec;
    }

    public Response get(String endpoint)              { return request().when().get(endpoint); }
    public Response post(String endpoint, Object body){ return request().body(body).when().post(endpoint); }
    public Response put(String endpoint, Object body) { return request().body(body).when().put(endpoint); }
    public Response delete(String endpoint)           { return request().when().delete(endpoint); }
}
