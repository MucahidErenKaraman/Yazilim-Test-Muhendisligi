package com.apitest;

import io.restassured.response.Response;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.*;

public class UpdateUserTest extends BaseTest {

    private static final int TEST_USER_ID = 2;

    @Test
    public void testUpdateUser_PUT_Returns200() {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "Janet Guncellendi");
        requestBody.put("job", "Kidemli Mudur");

        given()
            .spec(requestSpec)
            .body(requestBody)
        .when()
            .put("/users/" + TEST_USER_ID)
        .then()
            .statusCode(200)
            .body("name", equalTo("Janet Guncellendi"))
            .body("job", equalTo("Kidemli Mudur"))
            .body("updatedAt", notNullValue())
            .time(lessThan(RESPONSE_TIME_LIMIT_MS));
    }

    @Test
    public void testUpdateUser_PATCH_PartialUpdate_Returns200() {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("job", "Bas Muhendis");

        Response response = given()
            .spec(requestSpec)
            .body(requestBody)
        .when()
            .patch("/users/" + TEST_USER_ID)
        .then()
            .statusCode(200)
            .body("job", equalTo("Bas Muhendis"))
            .body("updatedAt", notNullValue())
            .time(lessThan(RESPONSE_TIME_LIMIT_MS))
            .extract().response();

        String updatedAt = response.jsonPath().getString("updatedAt");
        assertNotNull(updatedAt);
        assertTrue(updatedAt.length() > 10);
    }

    @Test
    public void testDeleteUser_Returns204() {
        given()
            .spec(requestSpec)
        .when()
            .delete("/users/" + TEST_USER_ID)
        .then()
            .statusCode(204)
            .body(emptyString())
            .time(lessThan(RESPONSE_TIME_LIMIT_MS));
    }
}
