package io.floci.aws.testing;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

/** SageMaker JSON requests of the default account in us-east-1, whose answers the caller checks. */
public final class SageMakerRequests {

    private SageMakerRequests() {
    }

    public static Response sageMaker(String action, String body) {
        return given().header("X-Amz-Target", "SageMaker." + action)
                .header("Authorization", EnforcementFixtures.auth("test", "sagemaker"))
                .contentType("application/x-amz-json-1.1")
                .body(body)
                .when().post("/");
    }
}
