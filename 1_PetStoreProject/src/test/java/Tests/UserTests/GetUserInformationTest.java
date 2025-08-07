package Tests.UserTests;

import ApiRequests.UserApiRequests;
import Objects.UserObjects.User;
import TestData.DataTestUser;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import java.util.Random;


public class GetUserInformationTest {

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
        System.out.println(testUser.getId());
        Response response = userApi.createUser(testUser);

        Assertions.assertEquals(200, response.getStatusCode(),
                "Неверный статус код при создании пользователя");

        Assertions.assertEquals(response.jsonPath().getLong("message"), expectedId,
                "Идентификатор ответа и запроса должны совпадать");
    }


    @DisplayName("GET /user/{username} - Получение информации о пользователе")
    @Execution(ExecutionMode.SAME_THREAD)
    @Test
    public void getUserInfoTest(){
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
        Response response = userApi.getUserByUsername(testUser.getUsername());
        Assertions.assertAll(
                () -> Assertions.assertEquals(testUser.getUsername(), response.jsonPath().getString("username"), "Не совпадают username"),
                () -> Assertions.assertEquals(testUser.getFirstName(), response.jsonPath().getString("firstName"), "Не совпадают firstName"),
                () -> Assertions.assertEquals(testUser.getLastName(), response.jsonPath().getString("lastName"), "Не совпадают lastName"),
                () -> Assertions.assertEquals(testUser.getEmail(), response.jsonPath().getString("email"), "Не совпадают email"),
                () -> Assertions.assertEquals(testUser.getPhone(), response.jsonPath().getString("phone"), "Не совпадают phone"),
                () -> Assertions.assertEquals(testUser.getUserStatus(), response.jsonPath().getInt("userStatus"),"Не совпадают userStatus" )
        );
    }

    @Execution(ExecutionMode.SAME_THREAD)
    @AfterEach
    public void tearDown() {
        Response deleteResponse = userApi.deleteUser(testUser.getUsername());
        Assertions.assertTrue(deleteResponse.getStatusCode() == 200 || deleteResponse.getStatusCode() == 404);
    }
}
