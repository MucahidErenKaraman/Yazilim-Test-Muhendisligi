package com.apitest;

import io.restassured.response.Response;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.*;

public class PostUserTest extends BaseTest {

    @Test
    public void testCreateUser_Returns201AndBody() {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "Ahmet Yilmaz");
        requestBody.put("job", "Yazilim Test Muhendisi");

        Response response = given()
            .spec(requestSpec)
            .body(requestBody)
        .when()
            .post("/users")
        .then()
            .statusCode(201)
            .body("name", equalTo("Ahmet Yilmaz"))
            .body("job", equalTo("Yazilim Test Muhendisi"))
            .body("id", notNullValue())
            .body("createdAt", notNullValue())
            .time(lessThan(RESPONSE_TIME_LIMIT_MS))
            .extract().response();

        String id = response.jsonPath().getString("id");
        assertNotNull(id);
        assertFalse(id.isEmpty());
    }

    @Test
    public void testCreateUser_OnlyName_Returns201() {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "Sadece Isim");

        given()
            .spec(requestSpec)
            .body(requestBody)
        .when()
            .post("/users")
        .then()
            .statusCode(201)
            .body("name", equalTo("Sadece Isim"))
            .body("id", notNullValue())
            .time(lessThan(RESPONSE_TIME_LIMIT_MS));
    }

    @Test
    public void testLogin_ValidCredentials_ReturnsToken() {
        Map<String, String> credentials = new HashMap<>();
        credentials.put("email", "eve.holt@reqres.in");
        credentials.put("password", "cityslicka");

        given()
            .spec(requestSpec)
            .body(credentials)
        .when()
            .post("/login")
        .then()
            .statusCode(200)
            .body("token", notNullValue())
            .body("token", not(emptyString()))
            .time(lessThan(RESPONSE_TIME_LIMIT_MS));
    }

    @Test
    public void testLogin_MissingPassword_Returns400() {
        Map<String, String> credentials = new HashMap<>();
        credentials.put("email", "eve.holt@reqres.in");

        given()
            .spec(requestSpec)
            .body(credentials)
        .when()
            .post("/login")
        .then()
            .statusCode(400)
            .body("error", equalTo("Missing password"))
            .time(lessThan(RESPONSE_TIME_LIMIT_MS));
    }

    @Test
    public void testRegister_ValidData_Returns200WithIdAndToken() {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("email", "eve.holt@reqres.in");
        requestBody.put("password", "pistol");

        Response response = given()
            .spec(requestSpec)
            .body(requestBody)
        .when()
            .post("/register")
        .then()
            .statusCode(200)
            .body("id", notNullValue())
            .body("token", notNullValue())
            .time(lessThan(RESPONSE_TIME_LIMIT_MS))
            .extract().response();

        int id = response.jsonPath().getInt("id");
        assertTrue(id > 0);
    }

    @Test
    public void testRegister_UndefinedUser_Returns400() {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("email", "bilinmeyen@test.com");
        requestBody.put("password", "123456");

        given()
            .spec(requestSpec)
            .body(requestBody)
        .when()
            .post("/register")
        .then()
            .statusCode(400)
            .body("error", equalTo("Note: Only defined users succeed registration"))
            .time(lessThan(RESPONSE_TIME_LIMIT_MS));
    }
}
