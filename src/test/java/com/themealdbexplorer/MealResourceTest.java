package com.themealdbexplorer;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
public class MealResourceTest {

    @Test
    public void testHealthEndpoint() {
        RestAssured.given()
                .when().get("/health")
                .then()
                .statusCode(200)
                .body("status", is("UP"));
    }

    @Test
    public void testGetCategories() {
        RestAssured.given()
                .when().get("/api/categories")
                .then()
                .statusCode(200)
                .body("categories", notNullValue());
    }

    @Test
    public void testSearchMeals() {
        RestAssured.given()
                .queryParam("q", "chicken")
                .when().get("/api/meals/search")
                .then()
                .statusCode(200)
                .body("meals", notNullValue());
    }

    @Test
    public void testSearchMealsWithoutQuery() {
        RestAssured.given()
                .when().get("/api/meals/search")
                .then()
                .statusCode(400);
    }

    @Test
    public void testGetRandomMeal() {
        RestAssured.given()
                .when().get("/api/meals/random")
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .body("name", notNullValue());
    }
}

