package ApiRequests;

import Objects.UserObjects.User;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.util.List;

import static io.restassured.RestAssured.given;

public class UserApiRequests {
    private static final String BASE_URL = "https://petstore.swagger.io/v2";

    public Response createUser(User user) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(user)
                .log().all()
                .when()
                .post("/user")
                .then()
                .log().ifError()
                .extract()
                .response();
    }


    public Response createUsersWithArray(List<User> users) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(users)
                .log().all()
                .when()
                .post("/user/createWithArray")
                .then()
                .log().ifError()
                .extract()
                .response();
    }


    public Response getUserByUsername(String username){
        return given()
                .baseUri(BASE_URL)
                .log().all()
                .accept(ContentType.JSON)
                .when()
                .get("/user/{username}", username)
                .then()
                .log().ifError()
                .extract()
                .response();
    }


    public Response loginUser(String username, String password) {
        return given()
                .baseUri(BASE_URL)
                .log().all()
                .accept(ContentType.JSON)
                .queryParam("username", username)
                .queryParam("password", password)
                .when()
                .get("/user/login")
                .then()
                .log().ifError()
                .extract()
                .response();
    }


    public Response deleteUser(String username) {
        return given()
                .baseUri(BASE_URL)
                .accept(ContentType.JSON)
                .log().all()
                .when()
                .delete("/user/" + username)
                .then()
                .log().ifError()
                .extract()
                .response();
    }
}
