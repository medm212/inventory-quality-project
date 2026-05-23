package inventory;

public interface ProductRepository {

    InventoryItem findById(String productId);
}