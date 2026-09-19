package real.api.pojo.BaseService;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class Base {
    private static final String Base_url="http://64.227.160.186:8080/";
    private RequestSpecification requestSpecification;

    public Base(){
        requestSpecification=given().baseUri(Base_url);
    }
    //Without Authorization
    public Response post_call(String endpoint,Object Payload){
        return requestSpecification.body(Payload).contentType(ContentType.JSON).accept(ContentType.JSON).post(endpoint);
    }
    //Without Authorization
    public Response get_call(String endpoint){

        return requestSpecification
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .get(endpoint);
    }
    //With Authorization
    public Response post_call(
            String endpoint,
            Object payload,
            String token
    ){

        return requestSpecification
                .header(
                        "Authorization",
                        "Bearer " + token
                )
                .body(payload)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .post(endpoint);
    }
    //With Authorization
    public Response get_call(String endpoint, String token){

        return requestSpecification
                .header("Authorization","Bearer " + token)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .get(endpoint);
    }
}
