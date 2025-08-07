package Tests.PetTests;

import Objects.PetObjects.Pet;
import TestData.DataTestPet;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.await;


public class UpdateExistingPetTest extends BasePetTest {

    @BeforeEach
    public void setUpTestPet() {
        testPet = DataTestPet.createDefaultPet();
        Response response = petApi.addNewPet(testPet);
        Assertions.assertEquals(200, response.getStatusCode(), "Неверный статус код ответа");
    }



    @Execution(ExecutionMode.SAME_THREAD)
    @DisplayName("Обновление данных питомца")
    @Test
    public void updatePetTest() {
        Pet updatedPet = DataTestPet.createUpdatedPet(testPet.getId());

        var responseRef = new Object() {
            Response response;
        };

        await().atMost(10, SECONDS)
                .untilAsserted(() -> {
                    responseRef.response = petApi.updatePet(updatedPet);
                    Assertions.assertEquals(200, responseRef.response.getStatusCode());
                });


        Response response = responseRef.response;
        Pet responsePet = responseRef.response.as(Pet.class);

        Assertions.assertAll(
                () -> Assertions.assertEquals(200, response.getStatusCode(),
                        "Неверный статус код при обновлении"),

                () -> {
                    Assertions.assertAll(
                            () -> Assertions.assertEquals(updatedPet.getId(), responsePet.getId(),
                                    "ID питомца не должен изменяться"),

                            () -> Assertions.assertEquals(DataTestPet.PET_NAME_UPDATED, responsePet.getName(),
                                    "Имя питомца не обновилось"),

                            () -> Assertions.assertEquals(DataTestPet.STATUS_UPDATED, responsePet.getStatus(),
                                    "Статус питомца не обновился"));

                });
    }

}