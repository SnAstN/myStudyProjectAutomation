package Tests.UserTests;

import ApiRequests.UserApiRequests;
import Objects.UserObjects.User;
import TestData.DataTestUser;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.List;


public class CreateUserTest {
    private final UserApiRequests userApi = new UserApiRequests();


    @DisplayName("POST /user - Создание пользователя")
    @ParameterizedTest(name = "Run #{index} with username: {0}")
    @MethodSource("TestData.DataTestUser#userDataProvider")
    public void postCreateUser(String username, String firstName, String lastName, String email,
                                            String password, String phone, int userStatus) {

        User testUser = DataTestUser.createDefaultUser(username, firstName, lastName, email,
                password, phone, userStatus);

        Long expectedId = testUser.getId();
        Response response = userApi.createUser(testUser);

        Assertions.assertEquals(200, response.getStatusCode(),
                "Неверный статус код при создании пользователя");


        Assertions.assertEquals(response.jsonPath().getLong("message"), expectedId,
                "Идентификатор ответа и запроса должны совпадать");

        Response getUserResponse = userApi.getUserByUsername(testUser.getUsername());
        Assertions.assertEquals(200, getUserResponse.getStatusCode(),
                "Пользователь " + testUser.getUsername() + " должен существовать");
        Response checkResponse = userApi.getUserByUsername(testUser.getUsername());
    }



    @DisplayName("POST /user/createWithArray - Создание нескольких пользователей")
    // судя по описанию createWithList и createWithArray  идентичны
    @Test
    public void postCreateWithArrayTest() {
        List<User> testUsers = DataTestUser.prepareTestUsersForArrayCreation();
        Response response = userApi.createUsersWithArray(testUsers);

        Assertions.assertAll(
                () -> Assertions.assertEquals(200, response.getStatusCode(),
                        "Неверный статус код при создании пользователей"),
                () -> Assertions.assertEquals(200, response.jsonPath().getInt("code"),
                        "Код ответа должен быть 200"));

        testUsers.forEach(testUser -> {
            Response getUserResponse = userApi.getUserByUsername(testUser.getUsername());
            Assertions.assertEquals(200, getUserResponse.getStatusCode(),
                    "Пользователь " + testUser.getUsername() + " должен существовать");
        });
    }
}
