package real.api.genericMap.Test;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import real.api.genericMap.BaseService.Auth;
import real.api.genericMap.Context.TestContext;
import real.api.genericMap.TestData.TestData;

import java.util.HashMap;
import java.util.Map;

public class signUpRequestTest {

    @Test
    public void signup() {

        Auth auth = new Auth();

        TestData data = new TestData();

        TestContext.setTestData(data);

        Map<String,Object> payload =
                new HashMap<>();

        payload.put(
                "username",
                data.getUsername()
        );

        payload.put(
                "password",
                data.getPassword()
        );

        payload.put(
                "email",
                data.getEmail()
        );

        payload.put(
                "firstName",
                data.getFirstName()
        );

        payload.put(
                "lastName",
                data.getLastName()
        );

        payload.put(
                "mobileNumber",
                data.getMobileNumber()
        );
        System.out.println("------" + payload);

        Response response = auth.signUp(payload);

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