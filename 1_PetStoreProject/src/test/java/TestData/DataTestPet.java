package TestData;

import Objects.PetObjects.Category;
import Objects.PetObjects.Pet;
import Objects.PetObjects.Tag;
import java.util.List;
import java.util.Random;


public class DataTestPet {

    public static final String CATEGORY_NAME = "dogs";
    public static final String CATEGORY_NAME_UPDATED = "cats";

    public static final String PET_NAME = "doggie";
    public static final String PET_NAME_UPDATED = "cat";

    public static final String STATUS = "available";
    public static final String STATUS_UPDATED = "sold";

    public static final String PHOTO_URL = "https://example.com/dog.jpg";
    public static final String PHOTO_URL_UPDATED = "https://example.com/cat.jpg";

    public static final String TAG_NAME = "cute";
    public static final String TAG_NAME_UPDATED = "fluffy";


    private static final Long DEFAULT_CATEGORY_ID = 1L;
    private static final Long UPDATED_CATEGORY_ID = 2L;

    private static final Long DEFAULT_TAG_ID = 1L;
    private static final Long UPDATED_TAG_ID = 2L;

    public static final String API_KEY = "special-key";


    public static Pet createDefaultPet() {
        Long id = generateId();
        return new Pet(id,
                new Category(DEFAULT_CATEGORY_ID, CATEGORY_NAME),
                PET_NAME,
                List.of(PHOTO_URL),
                List.of(new Tag(DEFAULT_TAG_ID, TAG_NAME)),
                STATUS);
    }


    public static Pet createUpdatedPet(Long petId) {
        return new Pet(petId,
                new Category(UPDATED_CATEGORY_ID, CATEGORY_NAME_UPDATED),
                PET_NAME_UPDATED,
                List.of(PHOTO_URL_UPDATED),
                List.of(new Tag(UPDATED_TAG_ID, TAG_NAME_UPDATED)),
                STATUS_UPDATED);
    }


    private static Long generateId() {
        return System.currentTimeMillis() + new Random().nextInt(1000);
    }
}