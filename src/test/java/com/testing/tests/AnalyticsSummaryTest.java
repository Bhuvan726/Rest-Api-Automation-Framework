package com.testing.tests;

import com.testing.base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AnalyticsSummaryTest extends BaseTest {

    @Test
    public void testSummaryApi_StatusCode() {
        given()
        .when()
            .get("/api/analytics/summary")
        .then()
            .statusCode(200);
    }

    @Test
    public void testSummaryApi_ResponseStructure() {
        given()
        .when()
            .get("/api/analytics/summary")
        .then()
            .statusCode(200)
            .body("$", not(empty()))
            .body("[0].totalTransactions", notNullValue())
            .body("[0].totalRevenue", notNullValue())
            .body("[0].averageTransaction", notNullValue())
            .body("[0].successCount", notNullValue())
            .body("[0].failedCount", notNullValue());
    }

    @Test
    public void testSummaryApi_ResponseTime() {
        given()
        .when()
            .get("/api/analytics/summary")
        .then()
            .time(lessThan(2000L));
    }
}