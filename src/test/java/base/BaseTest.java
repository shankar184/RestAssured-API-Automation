package base;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import specs.SpecFactory;

public class BaseTest {


    protected static RequestSpecification BASE_SPEC;

    @BeforeSuite(alwaysRun = true)
    public void setUpSuite() {
        RestAssured.requestSpecification = null;   // ensure no global spec
        BASE_SPEC = SpecFactory.request()
                .filter(new RequestLoggingFilter(LogDetail.ALL))
                .filter(new ResponseLoggingFilter(LogDetail.ALL));
    }



    @Step("Attach note: {msg}")
    protected void note(String msg) {
        // convenience method for readable steps in Allure
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        // Clean up between suite runs in IDE
        RestAssured.requestSpecification = null;
        RestAssured.responseSpecification = null;
    }
}
