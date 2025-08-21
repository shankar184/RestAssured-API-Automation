package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.annotations.Test;
import pojo.LoginRequest;
import pojo.LoginResponse;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class LoginTest extends BaseTest {


    @Test
    @Description("Successful login returns token")
    public void loginSuccess() {
        LoginRequest req = new LoginRequest("eve.holt@reqres.in", "cityslicka");

        LoginResponse res =
                given().spec(BASE_SPEC)
                        .body(req)
                        .when()
                        .post("/login")
                        .then()
                        .statusCode(200)
                        .body("token", not(emptyString()))
                        .extract().as(LoginResponse.class);

        note("Token: " + res.getToken());
    }


    @Test
    @Description("Login with missing password -> 400 with error")
    public void loginFail() {
        LoginRequest bad = new LoginRequest("peter@klaven", null);

        given().spec(BASE_SPEC)
                .body(bad)
                .when()
                .post("/login")
                .then()
                .statusCode(400)
                .body("error", equalTo("Missing password"));
    }
}
