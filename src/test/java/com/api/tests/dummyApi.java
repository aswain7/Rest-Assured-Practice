package com.api.tests;

import io.restassured.response.Response;
import org.junit.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class dummyApi {

    @Test
    public void getProducts() {

        Response response =
                given()
                        .when()
                        .get("https://dummyjson.com/products").then()
                .statusCode(200).extract().response();

        System.out.println(response.asPrettyString());
    }
}