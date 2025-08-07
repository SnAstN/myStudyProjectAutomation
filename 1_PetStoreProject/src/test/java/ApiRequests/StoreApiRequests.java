package ApiRequests;

import Objects.StoreObjects.Order;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class StoreApiRequests {
    private static final String BASE_URI = "https://petstore.swagger.io/v2";


    public Response createStore(Order testOrder) {
        return given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .body(testOrder)
                .log().all()
                .when()
                .post("/store/order")
                .then()
                .log().ifError()
                .extract()
                .response();


    }



    public Response deleteStore(Long createdOrderId) {
        return given()
                .baseUri(BASE_URI)
                .accept(ContentType.JSON)
                .log().all()
                .when()
                .delete("/store/order/{orderId}", createdOrderId)
                .then()
                .log().ifError()
                .extract()
                .response();

    }



    public Response getOrderById(Long createdOrderId){
        return given()
                .baseUri(BASE_URI)
                .log().all()
                .accept(ContentType.JSON)
                .when()
                .get("/store/order/{createdOrderId}", createdOrderId)
                .then()
                .log().ifError()
                .extract()
                .response();

    }


    public Response getInventory() {
        return given()
                .baseUri(BASE_URI)
                .log().all()
                .accept(ContentType.JSON)
                .when()
                .get("/store/inventory")
                .then()
                .log().ifError()
                .extract()
                .response();
    }
}
