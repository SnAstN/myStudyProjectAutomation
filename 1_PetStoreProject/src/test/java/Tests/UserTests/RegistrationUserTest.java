package Tests.UserTests;

import ApiRequests.UserApiRequests;
import Objects.UserObjects.User;
import TestData.DataTestUser;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import java.util.Random;


public class RegistrationUserTest {

    private final UserApiRequests userApi = new UserApiRequests();
    private User testUser;

    @Execution(ExecutionMode.SAME_THREAD)
    @BeforeEach
    public void setUpTestUser() {
        testUser = DataTestUser.createDefaultUser(
                "testUser_" + System.currentTimeMillis(),
                "Test",
                "User",
                "test_" + System.currentTimeMillis() + "@example.com",
                "password",
                "+7953" + (1000000 + new Random().nextInt(9000000)),
                0);
        Long expectedId = testUser.getId();
        Response response = userApi.createUser(testUser);

        Assertions.assertEquals(200, response.getStatusCode(),
                "Неверный статус код при создании пользователя");

        Assertions.assertEquals(response.jsonPath().getLong("message"), expectedId,
                "Идентификатор ответа и запроса должны совпадать");
    }

    @Execution(ExecutionMode.SAME_THREAD)
    @DisplayName("Вход пользователя в систему")
    @Test
    public void logsUserTest() {

        boolean userAvailable = false;
        for (int i = 0; i < 20; i++) {
            try {
                Thread.sleep(1000 * (i + 1));
                Response checkResponse = userApi.getUserByUsername(testUser.getUsername());
                if (checkResponse.getStatusCode() == 200) {
                    userAvailable = true;
                    break;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        if (!userAvailable) {
            Assertions.fail("Пользователь " + testUser.getUsername() + " не доступен после создания");
        }

        Response response = userApi.loginUser(testUser.getUsername(), testUser.getPassword());
        Assertions.assertEquals(200, response.getStatusCode(), "Статус код должен быть 200");

        Assertions.assertTrue(response.jsonPath().getString("message").startsWith("logged in user session:"),
                "Сообщение должно начинаться с 'logged in user session:'");


        String sessionId = response.jsonPath().getString("message")
                .replace("logged in user session:", "").trim();
        Assertions.assertFalse(sessionId.isEmpty(), "Session ID не должен быть пустым");


        Assertions.assertEquals(200, response.jsonPath().getInt("code"),
                "Поле 'code' должно быть равно 200");
    }


    @Execution(ExecutionMode.SAME_THREAD)
    @AfterEach
    public void tearDown() {
        Response deleteResponse = userApi.deleteUser(testUser.getUsername());

        Assertions.assertAll(
                () -> Assertions.assertEquals(200, deleteResponse.getStatusCode(),
                        "Статус код при удалении должен быть 200"),
                () -> Assertions.assertEquals(200, deleteResponse.jsonPath().getInt("code"),
                        "Поле 'code' в ответе должно быть 200"),
                () -> Assertions.assertEquals("unknown", deleteResponse.jsonPath().getString("type"),
                        "Поле 'type' должно быть 'unknown'"),
                () -> Assertions.assertEquals(testUser.getUsername(), deleteResponse.jsonPath().getString("message"),
                        "Поле 'message' должно содержать имя удаленного пользователя")
        );
    }
}
