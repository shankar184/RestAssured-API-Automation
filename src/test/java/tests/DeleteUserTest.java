package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteUserTest extends BaseTest {
    @Test
    @Description("DELETE should return 204 for success")
    public void deleteUser() {
        given().spec(BASE_SPEC)
                .when()
                .delete("/users/2")
                .then()
                .statusCode(204);
    }
}
