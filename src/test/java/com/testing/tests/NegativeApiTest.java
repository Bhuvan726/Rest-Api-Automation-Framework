package com.testing.tests;

import com.testing.base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class NegativeApiTest extends BaseTest {

    @Test
    public void testInvalidEndpoint_ShouldReturn404() {
        given()
        .when()
            .get("/api/invalid-endpoint")
        .then()
            .statusCode(404);
    }

    @Test
    public void testWrongMethod_ShouldReturn405() {
        given()
        .when()
            .get("/api/process")   // process is POST only
        .then()
            .statusCode(405);
    }

    @Test
    public void testInvalidDateFormat_ShouldReturn400() {
        given()
        .when()
            .get("/api/analytics/summary-range?start=invalid&end=invalid")
        .then()
            .statusCode(400);
    }
}