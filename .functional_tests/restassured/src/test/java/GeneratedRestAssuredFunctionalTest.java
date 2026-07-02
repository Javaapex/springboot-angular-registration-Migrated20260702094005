import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import io.restassured.http.ContentType;

class GeneratedRestAssuredFunctionalTest {
    private static final String BASE_URL = System.getenv().getOrDefault("BASE_URL", "http://localhost:59345");

    @Test
    void POST__auth_logout_returns_success_IAuthEndPointjava() {
        // Tests: IAuthEndPoint.java → POST /auth/logout
        given()
            .baseUri(BASE_URL)
        .when()
            .post("/auth/logout")
        .then()
            .statusCode(200);
    }

    @Test
    void POST__auth_login_returns_success_IAuthEndPointjava() {
        // Tests: IAuthEndPoint.java → POST /auth/login
        given()
            .baseUri(BASE_URL)
        .when()
            .post("/auth/login")
        .then()
            .statusCode(200);
    }

    @Test
    void POST___returns_success_RegistrationEndPointImpl() {
        // Tests: RegistrationEndPointImpl → POST /
        given()
            .baseUri(BASE_URL)
        .when()
            .post("/")
        .then()
            .statusCode(200);
    }

    @Test
    void Spring_Boot_actuator_health_endpoint_responds() {
        // Tests: SpringBootActuator → GET /actuator/health
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/actuator/health")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }
}
