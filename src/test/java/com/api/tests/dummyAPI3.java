package com.api.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

public class dummyAPI3 {
    @Test
public void login2(){


        String payload="{\n" +
                "    \"username\": \"emilys\",\n" +
                "    \"password\": \"emilyspass\",\n" +
                "    \"expiresInMins\": 30\n" +
                "  }";
        Response response=
        given().header("Content-Type","application/json")
                .header("Accept","application/json")
                .queryParam("test","true").baseUri("https://dummyjson.com").body(payload).
                post("/auth/login").then().statusCode(200).extract().response();

//        Assert.assertEquals(response.getStatusCode(),200);


        System.out.println(response.asPrettyString());

}
}
