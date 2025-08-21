package base;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.testng.annotations.BeforeClass;
import specs.SpecFactory;

public class BaseTest {

    @BeforeClass(alwaysRun = true)
    public void setup() {
        // Global default request spec with logs
        RestAssured.requestSpecification = SpecFactory.request()
                .filter(new RequestLoggingFilter(LogDetail.ALL))
                .filter(new ResponseLoggingFilter(LogDetail.ALL));
    }

    @Step("Attach note: {msg}")
    protected void note(String msg) {
        // convenience method for readable steps in Allure
    }
}
