package classes;

import interfacees.CardPayable;
import interfacees.PaymentMethod;

public class CreditCardPayment implements CardPayable, PaymentMethod {
    @Override
    public void processCreditCard(double amount) {
        System.out.println("Xử lý thanh toán thẻ tín dụng: " + (long) amount + " - Thành công");
    }

    @Override
    public void pay(double amount) {
        processCreditCard(amount);
    }
}