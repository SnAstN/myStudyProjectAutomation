package Tests.PetTests;

import ApiRequests.PetApiRequests;
import Objects.PetObjects.Pet;
import TestData.DataTestPet;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.await;

public abstract class BasePetTest {
    protected PetApiRequests petApi = new PetApiRequests();
    protected Pet testPet;

    @Execution(ExecutionMode.SAME_THREAD)
    @AfterEach
    public void tearDown() {
        if (testPet != null && testPet.getId() != null) {
            try {
                deletePet(testPet.getId());
            } catch (Exception e) {
                Assertions.fail("Ошибка при удалении питомца: " + e.getMessage());
            }
        }
    }

    protected void deletePet(Long petId) {
        await().atMost(10, SECONDS)
                .untilAsserted(() -> {
                    Response deleteResponse = petApi.deletePet(petId, DataTestPet.API_KEY);
                    Assertions.assertAll(
                            () -> Assertions.assertEquals(200, deleteResponse.getStatusCode()),
                            () -> Assertions.assertEquals("application/json", deleteResponse.getContentType())
                    );
                });

        await().atMost(10, SECONDS)
                .untilAsserted(() -> {
                    Response getResponse = petApi.getPetById(petId);
                    Assertions.assertEquals(404, getResponse.getStatusCode());
                });
    }
}

