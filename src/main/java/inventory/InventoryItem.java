package inventory;

public class InventoryItem {

    private final Product product;
    private int quantity;

    public InventoryItem(Product product, int quantity) {

        if (product == null) {
            throw new IllegalArgumentException("Produit invalide");
        }

        if (quantity < 0) {
            throw new IllegalArgumentException("Quantité invalide");
        }

        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Ajout invalide");
        }

        quantity += amount;
    }

    public void removeQuantity(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Retrait invalide");
        }

        if (amount > quantity) {
            throw new IllegalStateException("Stock insuffisant");
        }

        quantity -= amount;
    }
}