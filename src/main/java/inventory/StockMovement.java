package inventory;

import java.time.LocalDateTime;

public record StockMovement(
        String productId,
        int quantity,
        StockMovementType type,
        LocalDateTime createdAt
) {
}