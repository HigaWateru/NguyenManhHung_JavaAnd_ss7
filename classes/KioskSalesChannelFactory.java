package classes;

import interfacees.DiscountStrategy;
import interfacees.PaymentMethod;
import interfacees.NotificationService;
import interfacees.SalesChannelFactory;

public class KioskSalesChannelFactory implements SalesChannelFactory {
    @Override
    public DiscountStrategy createDiscountStrategy() {
        System.out.println("Áp dụng giảm giá 5% cho Kiosk tự động");
        return new PercentageDiscount(0.05);
    }

    @Override
    public PaymentMethod createPaymentMethod() {
        return new ZaloPayPayment();
    }

    @Override
    public NotificationService createNotificationService() {
        return new PrintNotification();
    }

    @Override
    public String getName() {
        return "Kiosk tự động";
    }
}