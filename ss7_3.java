import interfacees.PaymentMethod;
import classes.CODPayment;
import classes.CreditCardPayment;
import classes.MomoPayment;
import classes.PaymentProcessor;

public class ss7_3 {
    public static void main(String[] args) {
        PaymentMethod cod = new CODPayment();
        PaymentProcessor processor = new PaymentProcessor(cod);
        System.out.println("COD - Số tiền 500.000");
        processor.process(500_000);
        System.out.println();

        PaymentMethod card = new CreditCardPayment();
        processor.setPaymentMethod(card);
        System.out.println("Thẻ tín dụng - Số tiền 1.000.000");
        processor.process(1_000_000);
        System.out.println();

        PaymentMethod momo = new MomoPayment();
        processor.setPaymentMethod(momo);
        System.out.println("Ví MoMo - Số tiền 750.000");
        processor.process(750_000);
        System.out.println();

        PaymentMethod method = new CreditCardPayment();
        PaymentProcessor lspProcessor = new PaymentProcessor(method);
        System.out.println("Kiểm tra LSP - dùng CreditCardPayment");
        lspProcessor.process(200_000);

        method = new MomoPayment();
        lspProcessor.setPaymentMethod(method);
        System.out.println("Kiểm tra LSP - thay bằng MomoPayment");
        lspProcessor.process(200_000);
    }
}
