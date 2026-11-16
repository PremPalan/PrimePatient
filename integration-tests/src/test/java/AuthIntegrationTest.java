import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;


public class AuthIntegrationTest {
    private static final String TEST_PASSWORD = System.getenv().getOrDefault("TEST_USER_PASSWORD", "password123");

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = System.getenv().getOrDefault("GATEWAY_URL", "http://localhost:4004");
    }

    @Test
    public void shouldReturnOKWithValidToken() {
        // 1.Arrange
        // 2.Act
        // 3.assert

        String loginPayload = String.format("""
                    {
                        "email" : "testuser@test.com",
                        "password" : "%s"
                    }
                """, TEST_PASSWORD);

        Response response = given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("token", notNullValue())
                .extract()
                .response();

        System.out.println("Generated Token: " + response.jsonPath().getString("token"));
    }

    @Test
    public void shouldReturnUnauthorizedOnInvalidLogin() {
        // 1.Arrange
        // 2.Act
        // 3.assert

        String loginPayload = """
                    {
                        "email" : "invalid_user@test.com",
                        "password" : "wrongpassword"
                    }
                """;

        given()
            .contentType("application/json")
            .body(loginPayload)
            .when()
            .post("/auth/login")
            .then()
            .statusCode(401);
    }
}
