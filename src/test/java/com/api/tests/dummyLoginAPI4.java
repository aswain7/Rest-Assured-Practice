package com.api.tests;

import com.api.RequestModel.LoginRequest;
import com.api.ResponseModel.LoginResponse;
import com.api.base.AuthService;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class dummyLoginAPI4 {

    @Test()
    public void loginTest(){
        AuthService authService=new AuthService();
        LoginRequest loginRequest=new LoginRequest("emilyspass","30","emilys");
        Response response=authService.login(loginRequest);
        System.out.println(response.asPrettyString());
        Assert.assertEquals(response.getStatusCode(),200);
        LoginResponse loginResponse=response.as(LoginResponse.class);
        System.out.println(loginResponse.getAccessToken());
        Assert.assertEquals(loginResponse.getFirstName(),"Emily");

    }

}
