package com.testing.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

import org.junit.jupiter.api.Test;

import com.testing.base.BaseTest;

public class HealthApiTest extends BaseTest {

    @Test
    public void testHealthEndpoint_StatusCode() {
        given()
        .when()
            .get("/api/health")
        .then()
            .statusCode(200);
    }

    @Test
    public void testHealthEndpoint_ResponseTime() {
        given()
        .when()
            .get("/api/health")
        .then()
            .time(lessThan(2000L));
    }
}