package com.api.base;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;


//Wrapper Class
public class BaseService {
    private static final String BASEURL="https://dummyjson.com";
    private RequestSpecification requestSpecification;


   public BaseService(){
       requestSpecification=given().baseUri(BASEURL);
   }

   public Response postRequest(String endpoint, Object payload){
     return requestSpecification.body(payload).contentType(ContentType.JSON).accept(ContentType.JSON).post(endpoint);
   }

    
}
