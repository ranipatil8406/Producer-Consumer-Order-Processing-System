/**
 * Represents a customer order in the order-processing system.
 * Demonstrates encapsulation with private fields, a constructor,
 * public getters, and a formatted toString() method.
 */
public class Order {
    private final int orderId;
    private final String productName;

    /**
     * Constructs a new Order with the given ID and product name.
     *
     * @param orderId     unique identifier for the order
     * @param productName name of the ordered product
     */
    public Order(int orderId, String productName) {
        this.orderId = orderId;
        this.productName = productName;
    }

    /**
     * Returns the order ID.
     *
     * @return the order ID
     */
    public int getOrderId() {
        return orderId;
    }

    /**
     * Returns the product name.
     *
     * @return the product name
     */
    public String getProductName() {
        return productName;
    }

    @Override
    public String toString() {
        return "Order{id=" + orderId + ", product='" + productName + "'}";
    }
}
