package real.api.pojo.Test;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import real.api.pojo.BaseService.Auth;
import real.api.pojo.RequestModels.ForgotPasswordRequest;
import real.api.pojo.context.TestContext;

public class ForgotPasswordTest {

    @Test
    public void forgotPasswordTest() {

        Auth auth = new Auth();

        ForgotPasswordRequest request =
                new ForgotPasswordRequest(
                        TestContext.getTestData().getEmail()
                );

        Response response = auth.forgotPassword(request);

        System.out.println(response.asPrettyString());

        String message = response.jsonPath().getString("message");

        Assert.assertEquals(
                message,
                "If your email exists in our system, you will receive reset instructions."
        );
    }
}