package classes;

import interfacees.CODPayable;
import interfacees.PaymentMethod;

public class CODPayment implements CODPayable, PaymentMethod {
    @Override
    public void processCOD(double amount) {
        System.out.println("Xử lý thanh toán COD: " + (long) amount + " - Thành công");
    }

    @Override
    public void pay(double amount) {
        processCOD(amount);
    }
}