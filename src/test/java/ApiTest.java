import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

public class ApiTest {

    private static final long MAX_RESPONSE_TIME = 5000L;

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI =
                "https://jsonplaceholder.typicode.com";
    }

    // TC01 - Kayit getirme testi
    @Test
    @DisplayName("TC01 - GET: Kayit getirme")
    public void getPostTest() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", not(emptyOrNullString()))
                .time(lessThan(MAX_RESPONSE_TIME));
    }

    // TC02 - Yeni kayit olusturma testi
    @Test
    @DisplayName("TC02 - POST: Kayit olusturma")
    public void createPostTest() {
        given()
                .contentType("application/json")
                .body("""
                {
                    "title": "Software Testing",
                    "body": "API Test",
                    "userId": 1
                }
                """)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("Software Testing"))
                .body("body", equalTo("API Test"))
                .body("userId", equalTo(1))
                .body("id", notNullValue())
                .time(lessThan(MAX_RESPONSE_TIME));
    }

    // TC03 - Kaydin tamamini guncelleme testi
    @Test
    @DisplayName("TC03 - PUT: Kayit guncelleme")
    public void updatePostTest() {
        given()
                .contentType("application/json")
                .body("""
                {
                    "id": 1,
                    "title": "Updated Post",
                    "body": "Updated Content",
                    "userId": 1
                }
                """)
                .when()
                .put("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", equalTo("Updated Post"))
                .body("body", equalTo("Updated Content"))
                .time(lessThan(MAX_RESPONSE_TIME));
    }

    // TC04 - Kayit silme testi
    @Test
    @DisplayName("TC04 - DELETE: Kayit silme")
    public void deletePostTest() {
        given()
                .when()
                .delete("/posts/1")
                .then()
                .statusCode(200)
                .body(equalTo("{}"))
                .time(lessThan(MAX_RESPONSE_TIME));
    }

    // TC05 - Kismi guncelleme testi
    @Test
    @DisplayName("TC05 - PATCH: Kismi guncelleme")
    public void patchPostTest() {
        given()
                .contentType("application/json")
                .body("""
                {
                    "title": "Patched Title"
                }
                """)
                .when()
                .patch("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", equalTo("Patched Title"))
                .time(lessThan(MAX_RESPONSE_TIME));
    }

    // TC06 - Negatif test
    @Test
    @DisplayName("TC06 - Negatif Test: 404 Not Found")
    public void negativePostTest() throws Exception {

        java.net.http.HttpClient client =
                java.net.http.HttpClient.newHttpClient();

        java.net.http.HttpRequest request =
                java.net.http.HttpRequest.newBuilder()
                        .uri(java.net.URI.create(
                                RestAssured.baseURI + "/posts/99999"))
                        .header("Accept", "application/json")
                        .GET()
                        .build();

        long start = System.currentTimeMillis();

        var response = client.send(
                request,
                java.net.http.HttpResponse.BodyHandlers.ofString()
        );

        long duration = System.currentTimeMillis() - start;

        assertEquals(404, response.statusCode());
        assertTrue(duration < MAX_RESPONSE_TIME);
    }
}