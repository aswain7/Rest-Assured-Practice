package real.api.pojo.Test;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import real.api.pojo.BaseService.Auth;
import real.api.pojo.context.TestContext;
import real.api.pojo.RequestModels.signUpRequest;
import real.api.pojo.TestData.TestData;

public class signUpRequestTest {

    @Test
    public void signup() {

        Auth auth = new Auth();

        TestData data = new TestData();

        TestContext.setTestData(data);

        signUpRequest signrequest = new signUpRequest(
                data.getUsername(),
                data.getPassword(),
                data.getEmail(),
                data.getFirstName(),
                data.getLastName(),
                data.getMobileNumber()
        );
        System.out.println("------"+signrequest);

        Response response = auth.signUp(signrequest);

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        Assert.assertEquals(response.asPrettyString(),"User registered successfully!");
    }
}