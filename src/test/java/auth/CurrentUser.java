package auth;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CurrentUser {

    @Test
    public void get_current_user(){
        //Get Request specification of the request
        RequestSpecification requestSpec = RestAssured.given();

        //Specify base uri
        requestSpec.baseUri("https://hv-pos-test-api.haldavalley.com");
        requestSpec.basePath("/api/v1/auth/me");

        JSONObject payload = new JSONObject();
        payload.put("email", "admin@email.com");
        payload.put("password","admin123");

        String AuthToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjY1NDliYjM2MzkxODAxNWYxYTQ3OTU3NiIsImZpcnN0X25hbWUiOiJBZG1pbiIsImxhc3RfbmFtZSI6IlVzZXIiLCJlbWFpbCI6ImFkbWluQGVtYWlsLmNvbSIsImlhdCI6MTcwMTA4MTIxOCwiZXhwIjoxNzAxMTAyODE4fQ.-mMVOto1mpbflDIXzK5aKpiGzT8GVMPb3vkWjVH2lgI";

        requestSpec.header("Authorization:",AuthToken).contentType(ContentType.JSON).body(payload.toJSONString());

        //Perform get request
        //Response response = requestSpec.get();
        //Response response = requestSpec.post();
        Response response = requestSpec.auth().basic("admin@email.com","admin123").get();

        //Get response code
        int statusCode = response.getStatusCode();

        //Validate actual status code with expected
        //Assert.assertEquals(statusCode /*actual status code*/, 200 /*expected status code*/, "Correct status code received");

        //Validate response header
        String contentType = response.getHeader("Content-Type");
        System.out.println("Value of content type: " + contentType);
       /* String authorization = response.getHeader("Authorization");
        System.out.println("Token of Authorization: " + authorization);*/
        //Print Status line
        System.out.println("Response status:" + response.statusLine());
        System.out.println("Response body:" + response.body().asString());

    }
}
