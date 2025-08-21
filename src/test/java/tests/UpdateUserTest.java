package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UpdateUserTest extends BaseTest {

    @Test
    @Description("PUT updates replaces resource fields")
    public void updateUser(){
        given().spec(BASE_SPEC)
                . body(Map.of("name","neo","job","leader"))
                .when().put("/users/2")
                .then()
                .statusCode(200)
                .body("job", equalTo("leader"));
    }

    @Test
    @Description("PATCH partially updates fields")
    public void patchUpdateUser() {
        given().spec(BASE_SPEC)
                .body(Map.of("job", "the one"))
                .when()
                .patch("/users/2")
                .then()
                .statusCode(200)
                .body("job", equalTo("the one"));
    }

}
