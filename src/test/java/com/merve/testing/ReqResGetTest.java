package com.merve.testing;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ReqResGetTest {

    @BeforeClass
    public static void setup() {
        // ✅ Daha stabil public test servisi
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    // =========================
    // GET TEST
    // =========================
    @Test
    public void getPost_shouldReturn200_andExpectedBody_andFastResponse() {

        given()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200)
            .time(lessThan(2000L))
            .body("id", equalTo(1))
            .body("userId", equalTo(1))
            .body("title", not(emptyOrNullString())
);
    }

    // =========================
    // POST TEST (JSON body)
    // =========================
    @Test
    public void createPost_post_shouldReturn201_andExpectedBody_andFastResponse() {

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("title", "Merve Test");
        requestBody.put("body", "This is a sample API test.");
        requestBody.put("userId", 1);

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .time(lessThan(2000L))
            .body("title", equalTo("Merve Test"))
            .body("body", equalTo("This is a sample API test."))
            .body("userId", equalTo(1))
            .body("id", notNullValue()); // JSONPlaceholder genelde id döndürür
    }
}
