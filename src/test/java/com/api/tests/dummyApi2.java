package com.api.tests;



import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;


public class dummyApi2 {

    @Test
    public void login(){
        String payload="{\n" +
                "    \"username\": \"emilys\",\n" +
                "    \"password\": \"emilyspass\",\n" +
                "    \"expiresInMins\": 30\n" +
                "  }";
        Response response=
        given().header("Content-Type","application/json")
                .header("Accept","application/json")
                .queryParam("test","true").body(payload)
                .when().post("https://dummyjson.com/auth/login").then().statusCode(200).extract().response();

        System.out.println(response.asPrettyString());
    }
}
