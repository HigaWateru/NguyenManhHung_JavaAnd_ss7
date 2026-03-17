package classes;

import interfacees.EWalletPayable;
import interfacees.PaymentMethod;

public class MomoPayment implements EWalletPayable, PaymentMethod {
    @Override
    public void processMomo(double amount) {
        System.out.println("Xử lý thanh toán MoMo: " + (long) amount + " - Thành công");
    }

    @Override
    public void pay(double amount) {
        processMomo(amount);
    }
}