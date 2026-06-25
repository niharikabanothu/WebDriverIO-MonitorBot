package com.monitorbot.tests;

import com.monitorbot.api.ApiClient;
import com.monitorbot.utils.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.*;

public class ApiTest extends BaseTest {
    private ApiClient apiClient;

    @BeforeClass
    public void initApi() {
        apiClient = new ApiClient(ConfigReader.getApiUrl());
    }

    @Test(description = "GET /users - 200 OK")
    public void testGetUsers() {
        long start = System.currentTimeMillis();
        ReportManager.createTest("GET /users");
        Response response = apiClient.get("/users");
        boolean passed = response.statusCode() == 200;
        dashboard.recordResult(passed, System.currentTimeMillis() - start);
        Assert.assertEquals(response.statusCode(), 200);
        ReportManager.getTest().pass("GET /users returned 200");
    }

    @Test(description = "GET /users/{id} - valid ID")
    public void testGetUserById() {
        long start = System.currentTimeMillis();
        ReportManager.createTest("GET /users/1");
        Response response = apiClient.get("/users/1");
        boolean passed = response.statusCode() == 200;
        dashboard.recordResult(passed, System.currentTimeMillis() - start);
        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertNotNull(response.jsonPath().getString("id"));
        ReportManager.getTest().pass("User fetched successfully");
    }

    @Test(description = "POST /users - create user")
    public void testCreateUser() {
        long start = System.currentTimeMillis();
        ReportManager.createTest("POST /users");
        String body = "{\"name\":\"Niharika\",\"email\":\"niharika@test.com\"}";
        Response response = apiClient.post("/users", body);
        boolean passed = response.statusCode() == 201;
        dashboard.recordResult(passed, System.currentTimeMillis() - start);
        Assert.assertEquals(response.statusCode(), 201);
        ReportManager.getTest().pass("User created successfully");
    }

    @Test(description = "PUT /users/{id} - update user")
    public void testUpdateUser() {
        long start = System.currentTimeMillis();
        ReportManager.createTest("PUT /users/1");
        String body = "{\"name\":\"Updated Name\"}";
        Response response = apiClient.put("/users/1", body);
        boolean passed = response.statusCode() == 200;
        dashboard.recordResult(passed, System.currentTimeMillis() - start);
        Assert.assertEquals(response.statusCode(), 200);
        ReportManager.getTest().pass("User updated successfully");
    }

    @Test(description = "DELETE /users/{id}")
    public void testDeleteUser() {
        long start = System.currentTimeMillis();
        ReportManager.createTest("DELETE /users/1");
        Response response = apiClient.delete("/users/1");
        boolean passed = response.statusCode() == 200 || response.statusCode() == 204;
        dashboard.recordResult(passed, System.currentTimeMillis() - start);
        Assert.assertTrue(passed, "Delete should return 200 or 204");
        ReportManager.getTest().pass("User deleted successfully");
    }

    @Test(description = "GET /users/{id} - invalid ID boundary")
    public void testGetInvalidUser() {
        long start = System.currentTimeMillis();
        ReportManager.createTest("GET /users/99999");
        Response response = apiClient.get("/users/99999");
        boolean passed = response.statusCode() == 404;
        dashboard.recordResult(passed, System.currentTimeMillis() - start);
        Assert.assertEquals(response.statusCode(), 404);
        ReportManager.getTest().pass("404 returned for invalid ID");
    }
}
