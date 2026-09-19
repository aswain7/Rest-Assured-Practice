package real.api.hybridFramework.Test;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import real.api.hybridFramework.BaseService.Auth;
import real.api.hybridFramework.Context.ResponseContext;
import real.api.hybridFramework.Context.TestContext;
//import real.api.hybridFramework.ResponseModel_Optional.LoginResponse;
import real.api.hybridFramework.Utilities.JsonUtils;

public class LoginTest {

    @Test
    public void loginTest() throws Exception {

        Auth auth = new Auth();

        String payload = JsonUtils.getRequestBody(
                "login.json",
                TestContext.getTestData()
        );

        System.out.println(payload);

        Response response = auth.login(payload);

        System.out.println(response.asPrettyString());

//        // Deserialize JSON response into POJO
//        LoginResponse loginResponse =
//                response.as(LoginResponse.class);
//
//        System.out.println(loginResponse);
//
//        // Store useful values in ResponseContext
//        ResponseContext.setToken(
//                loginResponse.getToken()
//        );
//
//        ResponseContext.setEmail(
//                loginResponse.getEmail()
//        );
//
//        ResponseContext.setUserId(
//                loginResponse.getId()
//        );
    }
}