package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.UserCreateRequest;
import pojo.UserCreateResponse;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserTest extends BaseTest {

    /**
     * POJOs (Plain Old Java Objects) are needed in API testing for several reasons:
     * <ul>
     *   <li><b>Structured Data Handling:</b> POJOs represent request and response payloads as Java objects, making it easier to construct, read, and manipulate data in a type-safe way.</li>
     *   <li><b>Serialization/Deserialization:</b> Libraries like RestAssured can automatically convert (serialize) POJOs to JSON for requests and convert (deserialize) JSON responses back to POJOs. This avoids manual parsing and casting.</li>
     *   <li><b>Readability and Maintainability:</b> Using POJOs makes test code more readable and maintainable, as field names and types are explicit and errors are caught at compile time.</li>
     *   <li><b>Validation:</b> POJOs allow you to easily access and assert specific fields in the response, improving the clarity and reliability of your tests.</li>
     * </ul>
     */


    @Test
    @Description("Create user and validate schema + echo fields")
    public void createUser(){
        UserCreateRequest request = new UserCreateRequest("neo", "leader");

        Response resp =
                given().spec(BASE_SPEC)
                        .body(request)
                        .when()
                        .post("/users")
                        .then()
                        .statusCode(201)
                        .body(matchesJsonSchemaInClasspath("schemas/create_user_schema.json"))
                        .body("name", equalTo("neo"))
                        .body("job", equalTo("leader"))
                        .extract().response();

        UserCreateResponse created = resp.as(UserCreateResponse.class);
        note("New user id: " + created.getId());
    }


}
