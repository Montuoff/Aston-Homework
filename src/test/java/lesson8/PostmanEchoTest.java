package postmanecho;

import io.restassured.RestAssured;
import io.restassured.config.EncoderConfig;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anEmptyMap;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.nullValue;

class PostmanEchoTest {

    private static final String BASE_URL = "https://postman-echo.com";
    private static final String RAW_TEXT = "This is expected to be sent back as part of response body.";

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    @DisplayName("GET Request")
    void getRequest() {
        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.'x-forwarded-proto'", equalTo("https"))
                .body("url", equalTo(BASE_URL + "/get?foo1=bar1&foo2=bar2"));
    }

    @Test
    @DisplayName("POST Raw Text")
    void postRawText() {
        ValidatableResponse response = given()
                .contentType(ContentType.TEXT)
                .body(RAW_TEXT)
                .when()
                .post("/post")
                .then();

        checkRawTextEcho(response, "/post");
    }

    @Test
    @DisplayName("POST Form Data")
    void postFormData() {
        given()
                .config(RestAssured.config().encoderConfig(
                        EncoderConfig.encoderConfig()
                                .appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                .contentType(ContentType.URLENC)
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
                .when()
                .post("/post")
                .then()
                .log().all()
                .statusCode(200)
                .body("args", anEmptyMap())
                .body("files", anEmptyMap())
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.'x-forwarded-proto'", equalTo("https"))
                .body("headers.'content-type'", containsString("application/x-www-form-urlencoded"))
                .body("url", equalTo(BASE_URL + "/post"));
    }

    @Test
    @DisplayName("PUT Request")
    void putRequest() {
        ValidatableResponse response = given()
                .contentType(ContentType.TEXT)
                .body(RAW_TEXT)
                .when()
                .put("/put")
                .then();

        checkRawTextEcho(response, "/put");
    }

    @Test
    @DisplayName("PATCH Request")
    void patchRequest() {
        ValidatableResponse response = given()
                .contentType(ContentType.TEXT)
                .body(RAW_TEXT)
                .when()
                .patch("/patch")
                .then();

        checkRawTextEcho(response, "/patch");
    }

    @Test
    @DisplayName("DELETE Request")
    void deleteRequest() {
        ValidatableResponse response = given()
                .contentType(ContentType.TEXT)
                .body(RAW_TEXT)
                .when()
                .delete("/delete")
                .then();

        checkRawTextEcho(response, "/delete");
    }

    private static void checkRawTextEcho(ValidatableResponse response, String path) {
        response
                .statusCode(200)
                .body("args", anEmptyMap())
                .body("data", equalTo(RAW_TEXT))
                .body("files", anEmptyMap())
                .body("form", anEmptyMap())
                .body("json", nullValue())
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.'x-forwarded-proto'", equalTo("https"))
                .body("headers.'content-type'", containsString("text/plain"))
                .body("url", equalTo(BASE_URL + path));
    }
}