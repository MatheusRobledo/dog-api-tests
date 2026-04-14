package com.matheus.qa;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.notNullValue;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class DogApiTest {

    @Test
    public void deveListarRacas() {
        given()
        .when()
            .get("https://dog.ceo/api/breeds/list/all")
        .then()
            .statusCode(200)
            .body("message", notNullValue());
    }

    @Test
    public void deveBuscarImagemAleatoria() {
        given()
        .when()
            .get("https://dog.ceo/api/breeds/image/random")
        .then()
            .statusCode(200)
            .body("message", containsString("http"));
    }
}