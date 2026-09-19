package com.api.base;

import com.api.RequestModel.LoginRequest;
import io.restassured.response.Response;

public class AuthService extends BaseService  {
    private static final String BasePath="/auth/";

    public Response login(LoginRequest payload){
        return postRequest(BasePath+"login",payload);
    }

}


