package inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventoryServiceTDDTest {

    private ProductRepository repository;
    private InventoryService service;

    @BeforeEach
    void setUp() {

        repository = productId -> {

            if (productId.equals("PROD-001")) {

                Product product = new Product(
                        "PROD-001",
                        "Laptop",
                        999.99
                );

                return new InventoryItem(product, 10);
            }

            return null;
        };

        service = new InventoryService(repository);
    }

    @Test
    void addStockDoitAjouterQuantite() {

        StockMovement movement =
                service.addStock("PROD-001", 5);

        assertNotNull(movement);

        assertEquals(
                StockMovementType.IN,
                movement.type()
        );

        assertEquals(
                5,
                movement.quantity()
        );
    }

    @Test
    void removeStockDoitRetirerQuantite() {

        StockMovement movement =
                service.removeStock("PROD-001", 3);

        assertEquals(
                StockMovementType.OUT,
                movement.type()
        );
    }

    @Test
    void productIdNullDoitLeverException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addStock(null, 5)
        );
    }

    @Test
    void quantityNegativeDoitLeverException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addStock("PROD-001", -1)
        );
    }

    @Test
    void produitIntrouvableDoitLeverException() {

        assertThrows(
                ProductNotFoundException.class,
                () -> service.addStock("UNKNOWN", 5)
        );
    }

    @Test
    void stockInsuffisantDoitLeverException() {

        assertThrows(
                IllegalStateException.class,
                () -> service.removeStock("PROD-001", 50)
        );
    }

    @Test
    void addStockDoitRetournerMovementNonNull() {

        StockMovement movement =
                service.addStock("PROD-001", 2);

        assertNotNull(movement.createdAt());
    }

    @Test
    void removeStockDoitRetournerBonProduit() {

        StockMovement movement =
                service.removeStock("PROD-001", 1);

        assertEquals(
                "PROD-001",
                movement.productId()
        );
    }

    @Test
    void addStockAvecGrandeQuantiteDoitFonctionner() {

        StockMovement movement =
                service.addStock("PROD-001", 100);

        assertEquals(
                100,
                movement.quantity()
        );
    }

    @Test
    void removeStockAvecQuantiteExacteDoitFonctionner() {

        StockMovement movement =
                service.removeStock("PROD-001", 10);

        assertEquals(
                10,
                movement.quantity()
        );
    }
}