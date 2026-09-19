package real.api.pojo.Test;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import real.api.genericMap.BaseService.KYC;
import real.api.genericMap.Context.ResponseContext;

public class KYCStatusTest {

    @Test
    public void kycStatusTest() {

        KYC kyc = new KYC();

        String token =
                ResponseContext.getToken();

        Response response =
                kyc.status(token);

        System.out.println(
                response.asPrettyString()
        );

        Assert.assertEquals(
                response.getStatusCode(),
                200
        );
    }
}