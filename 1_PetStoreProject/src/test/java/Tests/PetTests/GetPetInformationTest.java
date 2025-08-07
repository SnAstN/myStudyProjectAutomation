package Tests.PetTests;

import Objects.PetObjects.Pet;
import TestData.DataTestPet;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.await;


public class GetPetInformationTest extends BasePetTest {

    @Execution(ExecutionMode.SAME_THREAD)
    @BeforeEach
    public void setUpTestPet() {
        testPet = DataTestPet.createDefaultPet();
        Response response = petApi.addNewPet(testPet);
        Assertions.assertEquals(200, response.getStatusCode(), "Неверный статус код ответа");
    }


    @Execution(ExecutionMode.SAME_THREAD)
    @DisplayName("Получение информации о питомце используя ID")
    @Test
    public void getPetInfoTest() {
        var responseRef = new Object() { Response response; };

        await().atMost(10, SECONDS)
                .untilAsserted(() -> {
                    responseRef.response = petApi.getPetById(testPet.getId());
                    Assertions.assertEquals(200, responseRef.response.getStatusCode());
                });

        Response response = responseRef.response;
        Assertions.assertAll(
                () -> Assertions.assertEquals(200, response.getStatusCode(),
                        "Статус код должен быть 200 (успешная операция)"),
                () -> {
                    Pet responsePet = response.as(Pet.class);
                    Assertions.assertAll(
                            () -> Assertions.assertEquals(testPet.getId(), responsePet.getId(),
                                    "ID питомца должен соответствовать тестовому"),

                            () -> Assertions.assertEquals(DataTestPet.PET_NAME, responsePet.getName(),
                                    "Имя питомца должно быть '" + DataTestPet.PET_NAME + "'"),

                            () -> Assertions.assertEquals(DataTestPet.STATUS, responsePet.getStatus(),
                                    "Статус питомца должен быть '" + DataTestPet.STATUS + "'"),

                            () -> Assertions.assertNotNull(responsePet.getCategory(),
                                    "Категория не должна быть null"),

                            () -> Assertions.assertEquals(testPet.getCategory().getId(),
                                    responsePet.getCategory().getId(),
                                    "ID категории должен соответствовать тестовому"),

                            () -> Assertions.assertEquals(DataTestPet.CATEGORY_NAME, responsePet.getCategory().getName(),
                                    "Название категории должно быть '" + DataTestPet.CATEGORY_NAME + "'"),

                            () -> Assertions.assertFalse(responsePet.getPhotoUrls().isEmpty(),
                                    "Список фото не должен быть пустым"),

                            () -> Assertions.assertEquals(DataTestPet.PHOTO_URL,
                                    responsePet.getPhotoUrls().get(0),
                                    "URL фото должен соответствовать тестовому"),

                            () -> Assertions.assertFalse(responsePet.getTags().isEmpty(),
                                    "Список тегов не должен быть пустым"),

                            () -> Assertions.assertEquals(testPet.getTags().get(0).getId(),
                                    responsePet.getTags().get(0).getId(),
                                    "ID тега должен соответствовать тестовому"),

                            () -> Assertions.assertEquals(DataTestPet.TAG_NAME, responsePet.getTags().get(0).getName(),
                                    "Название тега должно быть '" + DataTestPet.TAG_NAME + "'"));
                });
    }
}