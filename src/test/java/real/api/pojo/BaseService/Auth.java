package real.api.pojo.BaseService;

import io.restassured.response.Response;
import real.api.pojo.RequestModels.LoginRequest;
import real.api.pojo.RequestModels.ForgotPasswordRequest;
import real.api.pojo.RequestModels.signUpRequest;

public class Auth extends Base {
    private static final String base_url="api/auth/";
    public Response signUp(signUpRequest payload){
        return post_call(base_url+"signup",payload);
    }
    public Response login(LoginRequest payload){
        return post_call(base_url+"login",payload);
    }
    public Response forgotPassword(ForgotPasswordRequest payload){
        return post_call(base_url+"forgot-password",payload);
    }
    public Response resetPassword(Object payload){
        return post_call(base_url+"reset-password",payload);
    }

}
