package Tests.StoreTests;

import ApiRequests.StoreApiRequests;
import Objects.StoreObjects.Order;
import TestData.DataTestStore;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;


import java.util.Map;
import java.util.Set;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.await;

public class GetInformationStoreTest {

    private final StoreApiRequests storeApi = new StoreApiRequests();
    private Long createdOrderId;


    @BeforeEach
    public void testPlaceOrderForPet() {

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



    @Tag("StoreAPI")
    @DisplayName("Тесты API магазина: создание, получение и удаление заказов")
    @Test
    public void testGetOrderById() {
        Assertions.assertNotNull(createdOrderId, "Идентификатор заказа не должен быть пустым");
        Response response = storeApi.getOrderById(createdOrderId);


        Assertions.assertAll(
                () -> Assertions.assertEquals(200, response.getStatusCode(),
                        "Код состояния должен быть 200. Актуальный код состояния: " + response.asString()),
                () -> {
                    Order retrievedOrder = response.as(Order.class);
                    Assertions.assertAll(
                            () -> Assertions.assertEquals(createdOrderId, retrievedOrder.getId(),
                                    "Идентификатор заказа должны совпадать"),
                            () -> Assertions.assertEquals(1L, retrievedOrder.getPetId(),
                                    "Идентификатор домашнего питомца должен совпадать"),
                            () -> Assertions.assertEquals("placed", retrievedOrder.getStatus(),
                                    "Статус заказа должен быть таким же как и в тестовых данных"),
                            () -> Assertions.assertNotNull(retrievedOrder.getShipDate(),
                                    "Дата не должна быть нулевой"));
                }
        );
    }




    @Test
    @DisplayName("Получение инвентаря: проверка структуры и валидности данных")
    public void testGetInventoryByStatus() {
        Response response = storeApi.getInventory();

        Assertions.assertAll(
                () -> Assertions.assertEquals(200, response.getStatusCode(),
                        "Статус-код должен быть 200. Фактический: " + response.getStatusCode()),
                () -> {
                    Map<String, Integer> inventory = response.as(Map.class);

                    Assertions.assertAll(
                            () -> Assertions.assertNotNull(inventory, "Инвентарь не должен быть null"),
                            () -> Assertions.assertFalse(inventory.isEmpty(), "Инвентарь не должен быть пустым"),


                            () -> Assertions.assertTrue(
                                    inventory.keySet().stream()
                                            .anyMatch(status -> Set.of("available", "pending", "sold").contains(status)),
                                    "Инвентарь должен содержать хотя бы один стандартный статус (available/pending/sold). Фактические статусы: " + inventory.keySet()),
                            () -> inventory.forEach((status, quantity) ->
                                    Assertions.assertTrue(quantity >= 0,
                                            "Количество товаров для статуса '" + status + "' должно быть >= 0. Фактическое: " + quantity))
                    );
                }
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
