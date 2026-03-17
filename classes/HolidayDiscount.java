package classes;
import interfacees.DiscountStrategy;
public class HolidayDiscount implements DiscountStrategy {
    private static final double HOLIDAY_PERCENT = 0.15;
    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount * (1 - HOLIDAY_PERCENT);
    }
}

