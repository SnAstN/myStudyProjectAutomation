package TestData;
import Objects.UserObjects.User;

import org.junit.jupiter.api.DisplayName;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Stream;


@DisplayName("Базовая настройка данных для классов")
public class DataTestUser {


    public static Stream<Object[]> userDataProvider() {
        return Stream.of(
                new Object[]{"user1", "Test1", "User1", "Doe.doe@example.com", "password123", "+123456789", 1},
                new Object[]{"user2", "Test2", "User2", "Smith.smith@example.com", "qwerty", "+987654321", 0},
                new Object[]{"user3", "Test3", "User3", "User@example.com", "password", "+1111111111", 0}
        );
    }


    public static List<User> prepareTestUsersForArrayCreation() {
        return List.of(
                createDefaultUser("arrayUser1", "Array", "User1",
                        "array.user1@test.com", "password1", "+111111111", 1),
                createDefaultUser("arrayUser2", "Array", "User2",
                        "array.user2@test.com", "password2", "+222222222", 0),
                createDefaultUser("arrayUser3", "Array", "User3",
                        "array.user3@test.com", "password3", "+333333333", 1)
        );
    }


    public static User createDefaultUser(String username, String firstName,
                                         String lastName, String email,
                                         String password, String phone, Integer userStatus ) {
        Long id = System.currentTimeMillis() + new Random().nextInt(1000);
        User user = User.builder()
                .id(id)
                .username(username)
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .password(password)
                .phone(phone)
                .userStatus(userStatus)
                .build();
        return user;
    }


    public User createDefaultUser() {
        Long id = System.currentTimeMillis() + new Random().nextInt(1000);
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        User user = User.builder()
                .id(id)
                .username("testUser_" + uniqueId)
                .firstName("Test")
                .lastName("User")
                .email("testUser@example.com")
                .password("password")
                .phone("+79533652334")
                .userStatus(0)
                .build();
        return user;
    }
}
