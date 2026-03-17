package classes;

import interfacees.DiscountStrategy;
import interfacees.PaymentMethod;
import interfacees.NotificationService;
import interfacees.SalesChannelFactory;

public class MobileAppSalesChannelFactory implements SalesChannelFactory {
    @Override
    public DiscountStrategy createDiscountStrategy() {
        System.out.println("Áp dụng giảm giá 15% cho lần đầu");
        return new PercentageDiscount(0.15);
    }

    @Override
    public PaymentMethod createPaymentMethod() {
        return new MomoPayment() {
            @Override
            public void pay(double amount) {
                System.out.println("Xử lý thanh toán MoMo tích hợp");
                super.pay(amount);
            }
        };
    }

    @Override
    public NotificationService createNotificationService() {
        return new PushNotification();
    }

    @Override
    public String getName() {
        return "Mobile App";
    }
}