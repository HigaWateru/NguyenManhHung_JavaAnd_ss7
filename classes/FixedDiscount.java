package classes;
import interfacees.DiscountStrategy;
public class FixedDiscount implements DiscountStrategy {
    private final double amount;
    public FixedDiscount(double amount) {
        this.amount = amount;
    }
    @Override
    public double applyDiscount(double totalAmount) {
        double result = totalAmount - amount;
        return result < 0 ? 0 : result;
    }
}

