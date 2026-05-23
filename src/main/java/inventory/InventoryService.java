package inventory;

import java.time.LocalDateTime;

public class InventoryService {

    private final ProductRepository repository;

    public InventoryService(ProductRepository repository) {
        this.repository = repository;
    }

    public StockMovement addStock(String productId, int quantity) {

        validateProductId(productId);
        validateQuantity(quantity);

        InventoryItem item = repository.findById(productId);

        if (item == null) {
            throw new ProductNotFoundException(
                    "Produit introuvable"
            );
        }

        item.addQuantity(quantity);

        return new StockMovement(
                productId,
                quantity,
                StockMovementType.IN,
                LocalDateTime.now()
        );
    }

    public StockMovement removeStock(String productId, int quantity) {

        validateProductId(productId);
        validateQuantity(quantity);

        InventoryItem item = repository.findById(productId);

        if (item == null) {
            throw new ProductNotFoundException(
                    "Produit introuvable"
            );
        }

        item.removeQuantity(quantity);

        return new StockMovement(
                productId,
                quantity,
                StockMovementType.OUT,
                LocalDateTime.now()
        );
    }

    private void validateProductId(String productId) {

        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException(
                    "Product ID invalide"
            );
        }
    }

    private void validateQuantity(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantité invalide"
            );
        }
    }
}