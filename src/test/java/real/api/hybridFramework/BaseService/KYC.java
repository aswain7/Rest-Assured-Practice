package real.api.hybridFramework.BaseService;

import io.restassured.response.Response;

public class KYC extends Base{

    private static final String base_url = "api/kyc/";

    public Response status(String token){

        return get_call(
                base_url + "status",
                token
        );
    }
}
