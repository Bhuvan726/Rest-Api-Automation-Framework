package com.testing.tests;

import com.testing.base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class TopCustomersApiTest extends BaseTest {

    @Test
    public void testTopCustomers_StatusCode() {
        given()
        .when()
            .get("/api/analytics/top-customers")
        .then()
            .statusCode(200);
    }

    @Test
    public void testTopCustomers_ResponseStructure() {
        given()
        .when()
            .get("/api/analytics/top-customers")
        .then()
            .statusCode(200)
            .body("$", not(empty()))
            .body("[0].customerId", notNullValue())
            .body("[0].totalSpent", notNullValue());
    }

    @Test
    public void testTopCustomers_ResponseTime() {
        given()
        .when()
            .get("/api/analytics/top-customers")
        .then()
            .time(lessThan(2000L));
    }
}