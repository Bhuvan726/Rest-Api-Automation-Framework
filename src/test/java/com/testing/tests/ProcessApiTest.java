package com.testing.tests;

import com.testing.base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ProcessApiTest extends BaseTest {

    @Test
    public void testProcessApi_StatusCode() {
        given()
        .when()
            .post("/api/process")
        .then()
            .statusCode(200);
    }

    @Test
    public void testProcessApi_ResponseMessage() {
        given()
        .when()
            .post("/api/process")
        .then()
            .statusCode(200)
            .body(containsString("Analytics processed successfully"));
    }

    @Test
    public void testProcessApi_ResponseTime() {
        given()
        .when()
            .post("/api/process")
        .then()
            .time(lessThan(3000L));
    }
}