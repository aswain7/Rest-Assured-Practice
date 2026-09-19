package real.api.genericMap.Test;

import io.restassured.response.Response;
import real.api.genericMap.Context.ResponseContext;
import real.api.genericMap.BaseService.Auth;
import real.api.genericMap.Context.TestContext;

import java.util.HashMap;
import java.util.Map;

public class LoginTest {

    public void logintest() {

        Auth auth = new Auth();

        Map<String,Object> payload =
                new HashMap<>();

        payload.put(
                "username",
                TestContext
                        .getTestData()
                        .getUsername()
        );

        payload.put(
                "password",
                TestContext
                        .getTestData()
                        .getPassword()
        );

        Response response =
                auth.login(payload);

        System.out.println(
                response.asPrettyString()
        );

        String token =
                response
                        .jsonPath()
                        .getString("token");

        String email =
                response
                        .jsonPath()
                        .getString("email");

        int id =
                response
                        .jsonPath()
                        .getInt("id");

        ResponseContext.setToken(token);
        ResponseContext.setEmail(email);
        ResponseContext.setUserId(id);

    }
}