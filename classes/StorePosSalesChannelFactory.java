package classes;

import interfacees.DiscountStrategy;
import interfacees.PaymentMethod;
import interfacees.NotificationService;
import interfacees.SalesChannelFactory;

public class StorePosSalesChannelFactory implements SalesChannelFactory {
    @Override
    public DiscountStrategy createDiscountStrategy() {
        System.out.println("Áp dụng giảm giá thành viên tại cửa hàng (Holiday 15%)");
        return new HolidayDiscount();
    }

    @Override
    public PaymentMethod createPaymentMethod() {
        return new VNPayPayment() {
            @Override
            public void pay(double amount) {
                System.out.println("Xử lý thanh toán VNPay tại POS");
                super.pay(amount);
            }
        };
    }

    @Override
    public NotificationService createNotificationService() {
        return new PrintNotification();
    }

    @Override
    public String getName() {
        return "Store POS";
    }
}
