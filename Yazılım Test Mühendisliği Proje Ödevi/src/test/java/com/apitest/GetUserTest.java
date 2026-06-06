package com.apitest;

import io.restassured.response.Response;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.*;

public class GetUserTest extends BaseTest {

    @Test
    public void testGetUserList_Returns200AndCorrectPage() {
        given()
            .spec(requestSpec)
            .queryParam("page", 2)
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .body("data", not(empty()))
            .body("data.size()", greaterThan(0))
            .body("data[0].id", notNullValue())
            .body("data[0].email", containsString("@"))
            .time(lessThan(RESPONSE_TIME_LIMIT_MS));
    }

    @Test
    public void testGetSingleUser_Returns200AndCorrectData() {
        int userId = 2;

        given()
            .spec(requestSpec)
        .when()
            .get("/users/" + userId)
        .then()
            .statusCode(200)
            .body("data.id", equalTo(userId))
            .body("data.first_name", equalTo("Janet"))
            .body("data.last_name", equalTo("Weaver"))
            .body("data.email", notNullValue())
            .body("support.url", notNullValue())
            .time(lessThan(RESPONSE_TIME_LIMIT_MS));
    }

    @Test
    public void testGetSingleUser_NotFound_Returns404() {
        given()
            .spec(requestSpec)
        .when()
            .get("/users/9999")
        .then()
            .statusCode(404)
            .body(equalTo("{}"))
            .time(lessThan(RESPONSE_TIME_LIMIT_MS));
    }

    @Test
    public void testGetUserList_TotalCountIsPositive() {
        Response response = given()
            .spec(requestSpec)
            .queryParam("page", 1)
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .extract().response();

        int total = response.jsonPath().getInt("total");
        assertTrue("Toplam kullanici sayisi pozitif olmali", total > 0);

        int perPage = response.jsonPath().getInt("per_page");
        assertTrue("Sayfa basi kayit sayisi pozitif olmali", perPage > 0);
    }

    @Test
    public void testGetUserList_PerPageParam() {
        given()
            .spec(requestSpec)
            .queryParam("per_page", 3)
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .body("per_page", equalTo(3))
            .body("data.size()", equalTo(3))
            .time(lessThan(RESPONSE_TIME_LIMIT_MS));
    }
}
