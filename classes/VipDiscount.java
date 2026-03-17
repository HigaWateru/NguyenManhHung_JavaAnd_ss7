package classes;

import interfacees.DiscountStrategy;

public class VipDiscount implements DiscountStrategy {
    private final double percent;

    public VipDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public double applyDiscount(double totalAmount) {
        return totalAmount * (1 - percent);
    }
}

