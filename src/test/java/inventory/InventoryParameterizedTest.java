package inventory;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class InventoryParameterizedTest {

    @ParameterizedTest
    @CsvSource({
            "5, true",
            "10, true",
            "50, true"
    })
    void addStockDoitFonctionnerAvecPlusieursValeurs(
            int quantity,
            boolean expected
    ) {

        Product product =
                new Product(
                        "PROD-001",
                        "Laptop",
                        1000
                );

        InventoryItem item =
                new InventoryItem(product, 10);

        item.addQuantity(quantity);

        assertTrue(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "-1",
            "0",
            "-50"
    })
    void addQuantityInvalideDoitLeverException(
            int quantity
    ) {

        Product product =
                new Product(
                        "PROD-001",
                        "Laptop",
                        1000
                );

        InventoryItem item =
                new InventoryItem(product, 10);

        assertThrows(
                IllegalArgumentException.class,
                () -> item.addQuantity(quantity)
        );
    }
}