package com.chetanpande.automation.api;

import static io.restassured.RestAssured.given;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.Map;

/**
 * Reusable REST Assured client for API tests.
 */
public class ApiClient {

    private final RequestSpecification requestSpecification;

    /**
     * Creates an API client for a base URL.
     *
     * @param baseUrl API base URL
     */
    public ApiClient(String baseUrl) {
        this.requestSpecification = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }

    /**
     * Sends a GET request.
     *
     * @param path endpoint path
     * @return API response
     */
    public Response get(String path) {
        return given()
                .spec(requestSpecification)
                .when()
                .get(path);
    }

    /**
     * Sends a POST request with JSON body.
     *
     * @param path endpoint path
     * @param body request payload
     * @return API response
     */
    public Response post(String path, Map<String, Object> body) {
        return given()
                .spec(requestSpecification)
                .body(body)
                .when()
                .post(path);
    }

    /**
     * Sends a PUT request with JSON body.
     *
     * @param path endpoint path
     * @param body request payload
     * @return API response
     */
    public Response put(String path, Map<String, Object> body) {
        return given()
                .spec(requestSpecification)
                .body(body)
                .when()
                .put(path);
    }

    /**
     * Sends a PATCH request with JSON body.
     *
     * @param path endpoint path
     * @param body request payload
     * @return API response
     */
    public Response patch(String path, Map<String, Object> body) {
        return given()
                .spec(requestSpecification)
                .body(body)
                .when()
                .patch(path);
    }

    /**
     * Sends a DELETE request.
     *
     * @param path endpoint path
     * @return API response
     */
    public Response delete(String path) {
        return given()
                .spec(requestSpecification)
                .when()
                .delete(path);
    }
}
