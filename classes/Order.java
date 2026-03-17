package classes;
import java.util.HashMap;
import java.util.Map;

public class Order {
    private String orderId;
    private Customer customer;
    private Map<Product, Integer> items = new HashMap<>();
    private long totalAmount;
    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
    }
    public void addItem(Product product, int quantity) {
        items.put(product, quantity);
    }
    public String getOrderId() {
        return orderId;
    }
    public Customer getCustomer() {
        return customer;
    }
    public Map<Product, Integer> getItems() {
        return items;
    }
    public long getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(long totalAmount) {
        this.totalAmount = totalAmount;
    }
}