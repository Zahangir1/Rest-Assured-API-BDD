package auth;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class Login {

    @Test
    public void user_login() {
        RequestSpecification requestSpec = RestAssured.given();
        RestAssured.baseURI=("https://hv-pos-test-api.haldavalley.com");
        RestAssured.basePath= ("/api/v1/auth/login");

        JSONObject request = new JSONObject();
        request.put("email","admin@email.com");
        request.put("password", "admin123");

        given().
                header("Content-Type","application/json").
                accept(ContentType.JSON).
                body(request.toString()).
        given().
                header("Connection","keep-alive").
                accept(ContentType.JSON).
                body(request.toString()).
        when().
                post(baseURI).
        then().
                statusCode(200).
                /*body("access_token", equalTo("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjY1NDliYjM2MzkxODAxNWYxYTQ3OTU3NiIsImZpcnN0X25hbWUiOiJBZG1pbiIsImxhc3RfbmFtZSI6IlVzZXIiLCJpYXQiOjE3MDA0ODA1MDgsImV4cCI6MTcwMDUwMjEwOH0.-LaRo0oJQYAxdHI6NHsg-w532BgKAEkxSQc3Acf4x5Y")).*/
                /*body("token_type",equalTo("bearer")).*/
               /* body("expires_in", equalTo(21600)).*/
                /*body("success", equalTo("true")).*/
                body("message", equalTo("Auth Successful"));
                System.out.println("Auth Successful");

    }

}
