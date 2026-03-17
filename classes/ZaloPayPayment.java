package classes;

import interfacees.PaymentMethod;

public class ZaloPayPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Xử lý thanh toán ZaloPay: " + (long) amount + " - Thành công");
    }
}

