package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static java.util.Optional.empty;
import static java.util.function.Predicate.not;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;


public class UserApiTest extends BaseTest {


    @Test
    @Description("GET single user and validate schema + fields")
    public void getSingleUser() {
        given().
                when().
                get("/users/2").
                then().
                statusCode(200).
                body(matchesJsonSchemaInClasspath("schemas/user_single_schema.json"))
                .body("data.id", equalTo(2))
                .body("data.email", equalTo("reqres.in"));
    }


    @Test
    @Description("Get users list (page=2)")
    public void getUsersList() {
         given().
                queryParam("page", 2).
                 when().
                get("/users").
                then().
                statusCode(200).
                body("page", equalTo(2))
                .body("data", not(empty()));
    }

    @Test
    @Description("GET a non-existing user returns 404")
    public void userNotFound(){
        given().
                when().get("/users/23").
                then().statusCode(404);
    }


}
