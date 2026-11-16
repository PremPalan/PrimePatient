import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class PatientIntegrationTest {
    private static final String TEST_PASSWORD = System.getenv().getOrDefault("TEST_USER_PASSWORD", "password123");

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = System.getenv().getOrDefault("GATEWAY_URL", "http://localhost:4004");
    }

    @Test
    public void shouldReturnPatientsWithValidToken() {
        String loginPayload = String.format("""
                    {
                        "email" : "testuser@test.com",
                        "password" : "%s"
                    }
                """, TEST_PASSWORD);

        String token = given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .get("token");

        given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/patients")
                .then()
                .statusCode(200)
                .body("patients", notNullValue());
    }
}
