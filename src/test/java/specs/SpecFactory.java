package specs;

import config.ConfigLoader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.lessThan;

public class SpecFactory {

    public static RequestSpecification request() {
        String baseUrl  = ConfigLoader.get("base.url");
        String basePath = ConfigLoader.get("base.path");
        long timeout    = Long.parseLong(ConfigLoader.get("timeout.ms"));

        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setBasePath(basePath)
                .addHeader("x-api-key", ConfigLoader.get("reqres.api.key"))

                .setContentType(ContentType.JSON)
                .log(LogDetail.METHOD)
                .log(LogDetail.URI)
                .log(LogDetail.BODY)
                .build();
    }

    public static ResponseSpecification okJson() {
        long timeout = Long.parseLong(ConfigLoader.get("timeout.ms"));
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .expectResponseTime(lessThan(timeout))
                .build();
    }
}
