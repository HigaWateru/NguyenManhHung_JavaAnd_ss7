package classes;

import interfacees.PaymentMethod;

public class VNPayPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Xử lý thanh toán VNPay: " + (long) amount + " - Thành công");
    }
}

