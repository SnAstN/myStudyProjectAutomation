package Tests.StoreTests;

import ApiRequests.StoreApiRequests;
import Objects.StoreObjects.Order;
import TestData.DataTestStore;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.await;


public class PlaceOrderTest {
    private final StoreApiRequests storeApi = new StoreApiRequests();
    private Long createdOrderId;

    @DisplayName("Оформить заказ на домашнее животное")
    @Test()
    public void testPlaceOrderForPet()  {
        Order testOrder = DataTestStore.getDefaultOrder();

        Response response = storeApi.createStore(testOrder);
        this.createdOrderId = testOrder.getId();

        await().atMost(10, SECONDS)
                .untilAsserted(() -> {
                    Response getResponse = storeApi.getOrderById(createdOrderId);
                    Assertions.assertEquals(200, getResponse.getStatusCode());
                });

        Assertions.assertAll(
                () -> Assertions.assertEquals(200, response.getStatusCode(), "Код состояния должен быть 200. Актуальный код состояния: " + response.asString()),
                () -> Assertions.assertEquals(testOrder.getId(), response.as(Order.class).getId()),
                () -> Assertions.assertNotNull(response.as(Order.class).getShipDate())
        );
    }


    @AfterEach
    public void deleteTestOrder() {
        if (createdOrderId != null) {
            await().atMost(10, SECONDS)
                    .pollInterval(1, SECONDS)
                    .untilAsserted(() -> {
                        Response deleteResponse = storeApi.deleteStore(createdOrderId);
                        Assertions.assertAll(
                                () -> Assertions.assertEquals(200, deleteResponse.getStatusCode(),
                                        "Неверный статус код при удалении заказа"),
                                () -> Assertions.assertEquals("application/json", deleteResponse.getContentType(),
                                        "Неверный Content-Type в ответе"),
                                () -> Assertions.assertEquals(200, deleteResponse.jsonPath().getInt("code"),
                                        "Код в теле ответа должен быть 200")
                        );
                    });

            await().atMost(10, SECONDS)
                    .pollInterval(1, SECONDS)
                    .untilAsserted(() -> {
                        Response getResponse = storeApi.getOrderById(createdOrderId);
                        Assertions.assertEquals(404, getResponse.getStatusCode(),
                                "Заказ должен возвращать 404 после удаления");
                    });
        }
    }

}
