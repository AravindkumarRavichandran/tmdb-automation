package com.tmdb.automation.tests.api;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.tmdb.automation.api.routes.ApiRoutes;

public class ApiTest {

    @Test(description = "Verify HOME endpoint returns valid HTML response")
    public void verifyHomeEndpoint() {

        Response response =
            given()
                .baseUri(ApiRoutes.BASE_URI)
            .when()
                .get()
            .then()
                .extract().response();

        int statusCode = response.statusCode();
        System.out.println(statusCode);
        String contentType = response.getHeader("Content-Type");

        Assert.assertEquals(statusCode, 200, "Expected status code 200");
        Assert.assertTrue(
            contentType.contains("text/html"),
            "Expected HTML response for frontend route"
        );

        String body = response.getBody().asString();

        Assert.assertTrue(body.length() > 1000, "Response body should not be empty");
        Assert.assertTrue(body.contains("html"), "Response should contain HTML structure");
        Assert.assertTrue(
            body.toLowerCase().contains("tmdb") || body.toLowerCase().contains("movie"),
            "Page should contain TMDB content"
        );
    }
    
    @Test(description = "Verify TRENDING route is client-side only")
    public void verifyTrendingEndpoint() {

        Response response =
            given()
                .baseUri(ApiRoutes.BASE_URI)
            .when()
                .get(ApiRoutes.TREND)
            .then()
                .extract().response();
        
        int statusCode = response.statusCode();
        System.out.println(statusCode);
        
        Assert.assertTrue(
        	    response.statusCode() <= 404,
        	    "Frontend route should not return server error"
        	);

        String body = response.getBody().asString();

        Assert.assertFalse(
            body.toLowerCase().contains("movie"),
            "Trending is a client-side route, not server-rendered"
        );
    }

}
