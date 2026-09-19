package real.api.pojo.Test;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import real.api.pojo.BaseService.Auth;
import real.api.pojo.ResponseModels.LoginResponse;
import real.api.pojo.context.ResponseContext;
import real.api.pojo.context.TestContext;
import real.api.pojo.RequestModels.LoginRequest;

public class LoginTest {

    @Test
    public void logintest() {

        Auth auth = new Auth();

        LoginRequest loginRequest = new LoginRequest(
                TestContext.getTestData().getUsername(),
                TestContext.getTestData().getPassword()
        );

        Response response = auth.login(loginRequest);
        LoginResponse loginresponse = new LoginResponse();
        loginresponse = response.as(LoginResponse.class);
        System.out.println(response.asPrettyString());
        System.out.println(loginresponse.getEmail());
        ResponseContext.setToken(
                loginresponse.getToken()
        );

    }
}