package com.testing.tests;

import com.testing.base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class DateRangeApiTest extends BaseTest {

    @Test
    public void testValidDateRange_StatusCode() {
        given()
        .when()
            .get("/api/analytics/summary-range?start=2026-04-12T00:00:00&end=2026-04-12T23:59:59")
        .then()
            .statusCode(200);
    }

    @Test
    public void testValidDateRange_ResponseStructure() {
        given()
        .when()
            .get("/api/analytics/summary-range?start=2026-04-12T00:00:00&end=2026-04-12T23:59:59")
        .then()
            .statusCode(200)
            .body("totalTransactions", notNullValue())
            .body("totalRevenue", notNullValue())
            .body("averageTransaction", notNullValue())
            .body("successCount", notNullValue())
            .body("failedCount", notNullValue());
    }

    @Test
    public void testValidDateRange_ResponseTime() {
        given()
        .when()
            .get("/api/analytics/summary-range?start=2026-04-12T00:00:00&end=2026-04-12T23:59:59")
        .then()
            .time(lessThan(2000L));
    }
}