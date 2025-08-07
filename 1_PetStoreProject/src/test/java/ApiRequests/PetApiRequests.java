package ApiRequests;

import Objects.PetObjects.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PetApiRequests {
    private static final String BASE_URI = "https://petstore.swagger.io/v2";


    public Response addNewPet(Pet pet) {
        return given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .body(pet)
                .log().all()
                .when()
                .post("/pet")
                .then()
                .log().ifError()
                .extract()
                .response();
    }


    public Response deletePet(Long petId, String apiKey) {
        return given()
                .baseUri(BASE_URI)
                .accept(ContentType.JSON)
                .header("api_key", apiKey)
                .log().method().log().uri().log().headers().log().body()
                .when()
                .delete("/pet/{petId}", petId)
                .then()
                .log().ifError()
                .extract()
                .response();
    }


    public Response getPetById(Long petId) {
        return given()
                .baseUri(BASE_URI)
                .log().all()
                .accept(ContentType.JSON)
                .when()
                .get("/pet/{petId}", petId)
                .then()
                .log().ifError()
                .extract()
                .response();
    }

    public Response updatePet(Pet pet) {
        return given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .body(pet)
                .log().method().log().uri().log().body()
                .when()
                .put("/pet")
                .then()
                .log().ifError()
                .extract()
                .response();
    }
}
