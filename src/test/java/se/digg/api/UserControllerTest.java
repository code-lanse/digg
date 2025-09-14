package se.digg.api;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class UserControllerTest {
    @Test
    void getUserReturns200WhenUserExists() {
        given()
                .contentType("application/json")
                .body("{\"id\":1,\"name\":\"John Doe\",\"email\":\"john.doe@example.com\"}")
                .when().post("/v1/digg/user")
                .then()
                .statusCode(200);

        given()
                .when().get("/v1/digg/user/1")

                .then()
                .statusCode(200);
    }

    @Test
    void getUserReturns404WhenUserDoesNotExist() {
        given()
                .when().get("/v1/digg/user/999")
                .then()
                .statusCode(404);
    }

    @Test
    void listUsersReturns200WithValidPageAndSize() {
        given()
                .queryParam("page", 1)
                .queryParam("size", 10)
                .when().get("/v1/digg/user")
                .then()
                .statusCode(200);
    }

    @Test
    void listUsersReturns200() {
        given()
                .queryParam("page", 1)
                .queryParam("size", 10)
                .when().get("/v1/digg/user")
                .then()
                .statusCode(200);
    }

    @Test
    void listUsersReturns500WhenPageOrSizeIsInvalid() {
        given()
                .queryParam("page", 0)
                .queryParam("size", 10)
                .when().get("/v1/digg/user")
                .then()
                .statusCode(500);
    }

    @Test
    void createUserReturns200WhenUserIsCreated() {
        given()
                .contentType("application/json")
                .body("{\"name\":\"John Doe\",\"email\":\"john.doe@example.com\"}")
                .when().post("/v1/digg/user")
                .then()
                .statusCode(200);
    }

    @Test
    void deleteUserReturns200WhenUserIsDeleted() {
        given()
                .when().delete("/v1/digg/user/1")
                .then()
                .statusCode(200);
    }

    @Test
    void deleteUserReturns200WhenUserDoesNotExist() {
        given()
                .when().delete("/v1/digg/user/999")
                .then()
                .statusCode(200);
    }

    @Test
    void updateUserReturns200WhenUserIsUpdated() {
        given()
                .contentType("application/json")
                .body("{\"name\":\"Jane Doe\",\"email\":\"jane.doe@example.com\"}")
                .when().patch("/v1/digg/user/1")
                .then()
                .statusCode(200);
    }

    @Test
    void generateUsersReturns200WhenUsersAreGenerated() {
        given()
                .when().post("/v1/digg/user/generate-users/10")
                .then()
                .statusCode(200);
    }

}