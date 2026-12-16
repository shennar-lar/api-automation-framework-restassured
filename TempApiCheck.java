import io.restassured.RestAssured;

public class TempApiCheck {
    public void testGetUser() {
        RestAssured.given()
            .header("Authorization", "Bearer hardcoded-secret-token-123")
            .when()
            .get("https://api.example.com/users/1");
    }
}
