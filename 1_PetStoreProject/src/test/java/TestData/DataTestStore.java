package TestData;

import Objects.StoreObjects.Order;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class DataTestStore {

    public static Order getDefaultOrder() {
        return new Order(1L, 1L, 1L,
                Instant.now().truncatedTo(ChronoUnit.SECONDS).toString(),
                "placed", true);
    }

}
