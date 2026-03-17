package classes;
import java.util.Map;

import interfacees.DiscountStrategy;

public class OrderCalculator {
    private DiscountStrategy discountStrategy;

    public OrderCalculator() {
        this.discountStrategy = new NoDiscount();
    }
    public OrderCalculator(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }
    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }
    public long calculateTotal(Order order) {
        long total = 0;
        for (Map.Entry<Product, Integer> entry : order.getItems().entrySet()) {
            Product p = entry.getKey();
            int quantity = entry.getValue();
            total += p.getPrice() * quantity;
        }
        return total;
    }
    public double calculateTotalWithDiscount(Order order) {
        long rawTotal = calculateTotal(order);
        return discountStrategy.applyDiscount(rawTotal);
    }
}