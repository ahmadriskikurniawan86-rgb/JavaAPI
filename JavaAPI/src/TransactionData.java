public class TransactionData {
    private String productId;
    private String productName;
    private int quantity;
    private double unitPrice;

    // Constructor
    public TransactionData(String productId, String productName, int quantity, double unitPrice) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    // Getters
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    // Calculate Total Price
    public double getTotalPrice() {
        return (double) quantity * unitPrice;
    }

    @Override
    public String toString() {
        return "ID: " + productId +
                " | Produk: " + productName +
                " | Qty: " + quantity +
                " | Harga/Unit: " + String.format("%,.2f", unitPrice) +
                " | TOTAL: " + String.format("%,.2f", getTotalPrice());
    }
}