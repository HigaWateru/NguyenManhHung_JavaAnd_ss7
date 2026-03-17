package classes;

import interfacees.DiscountStrategy;
import interfacees.PaymentMethod;
import interfacees.NotificationService;
import interfacees.SalesChannelFactory;

public class WebsiteSalesChannelFactory implements SalesChannelFactory {
    @Override
    public DiscountStrategy createDiscountStrategy() {
        System.out.println("Áp dụng giảm giá 10% cho đơn hàng website");
        return new PercentageDiscount(0.10);
    }

    @Override
    public PaymentMethod createPaymentMethod() {
        return new CreditCardPayment() {
            @Override
            public void pay(double amount) {
                System.out.println("Xử lý thanh toán thẻ tín dụng qua cổng thanh toán online");
                super.pay(amount);
            }
        };
    }

    @Override
    public NotificationService createNotificationService() {
        return new EmailNotification();
    }

    @Override
    public String getName() {
        return "Website";
    }
}