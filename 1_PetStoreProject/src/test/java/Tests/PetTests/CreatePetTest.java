package Tests.PetTests;

import Objects.PetObjects.Pet;

import TestData.DataTestPet;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;


public class CreatePetTest extends BasePetTest {

    @DisplayName("Создание pet")
    @RepeatedTest(3)
    public void postCreatePet() {
        testPet = DataTestPet.createDefaultPet();

        Long expectedId = testPet.getId();
        Response response = petApi.addNewPet(testPet);
        Assertions.assertAll(
                () -> Assertions.assertEquals(200, response.getStatusCode(),
                        "Неверный статус код ответа"),

                () -> {
                    Pet createdPet = response.as(Pet.class);
                    Assertions.assertAll(
                            () -> Assertions.assertEquals(expectedId, createdPet.getId(),
                                    "ID питомца не совпадает"),
                            () -> Assertions.assertEquals("doggie", createdPet.getName(),
                                    "Имя питомца не совпадает"),
                            () -> Assertions.assertEquals("available", createdPet.getStatus(),
                                    "Статус питомца не совпадает"),
                            () -> Assertions.assertNotNull(createdPet.getCategory(),
                                    "Категория не должна быть null"),
                            () -> Assertions.assertEquals("dogs", createdPet.getCategory().getName(),
                                    "Название категории не совпадает"),
                            () -> Assertions.assertFalse(createdPet.getPhotoUrls().isEmpty(),
                                    "Список фото не должен быть пустым"),
                            () -> Assertions.assertEquals("https://example.com/dog.jpg",
                                    createdPet.getPhotoUrls().get(0),
                                    "URL фото не совпадает"),
                            () -> Assertions.assertFalse(createdPet.getTags().isEmpty(),
                                    "Список тегов не должен быть пустым"),
                            () -> Assertions.assertEquals("cute", createdPet.getTags().get(0).getName(),
                                    "Название тега не совпадает")
                    );
                },

                () -> Assertions.assertEquals("application/json",
                        response.getContentType(),
                        "Content-Type должен быть application/json")
        );
    }
}
