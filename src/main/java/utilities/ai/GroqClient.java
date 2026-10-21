package utilities.ai;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GroqClient {

    private GroqClient() {
    }

    public static String complete(String apiKey,
                                  String baseUrl,
                                  String model,
                                  String systemPrompt,
                                  String userPrompt) {

        String requestBody =
                ChatRequestBuilder.build(
                        model,
                        systemPrompt,
                        userPrompt);

        Response response =
                given()
                        .relaxedHTTPSValidation()
                        .baseUri(baseUrl)
                        .header("Authorization",
                                "Bearer "
                                        + apiKey)
                        .header("Content-Type",
                                "application/json")
                        .body(requestBody)
                        .when()
                        .post("/chat/completions")
                        .then()
                        .extract()
                        .response();

        if (response.getStatusCode() != 200) {

            throw new IllegalStateException(
                    "AI provider returned HTTP "
                            + response.getStatusCode()
                            + " : "
                            + response.asString());
        }

        String content =
                response.jsonPath()
                        .getString("choices[0].message.content");

        if (content == null
                || content.trim()
                .isEmpty()) {

            throw new IllegalStateException(
                    "AI provider returned an empty response");
        }

        return content.trim();
    }
}
