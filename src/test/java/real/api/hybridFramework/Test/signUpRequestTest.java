package real.api.hybridFramework.Test;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import real.api.hybridFramework.BaseService.Auth;
import real.api.hybridFramework.TestData.TestData;
import real.api.hybridFramework.Utilities.JsonUtils;
import real.api.hybridFramework.Context.TestContext;

public class signUpRequestTest {

    @Test
    public void signup() throws Exception {

        Auth auth = new Auth();

        TestData data = new TestData();

        TestContext.setTestData(data);

        String payload =
                JsonUtils.getRequestBody(
                        "signup.json",
                        data
                );

        System.out.println("------" + payload);

        Response response =
                auth.signUp(payload);

        System.out.println(response.asPrettyString());

        Assert.assertEquals(
                response.getStatusCode(),
                200
        );

        Assert.assertEquals(
                response.asPrettyString(),
                "User registered successfully!"
        );
    }
}