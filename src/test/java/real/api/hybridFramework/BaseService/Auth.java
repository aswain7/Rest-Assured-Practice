package real.api.hybridFramework.BaseService;

import io.restassured.response.Response;

public class Auth extends Base{
    private static final String base_url="api/auth/";
    public Response signUp(Object payload){
        return post_call(base_url+"signup",payload);
    }
    public Response login(Object payload){
        return post_call(base_url+"login",payload);
    }
    public Response forgotPassword(Object payload){
        return post_call(base_url+"forgot-password",payload);
    }
    public Response resetPassword(Object payload){
        return post_call(base_url+"reset-password",payload);
    }

}
