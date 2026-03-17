package classes;

import interfacees.NotificationService;

public class EmailService implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Gửi email đến " + recipient + ": " + message);
    }

    public void sendOrderConfirmation(Order order) {
        String recipient = order.getCustomer().getEmail();
        String message = "Đơn hàng " + order.getOrderId() + " đã được tạo";
        send(message, recipient);
    }
}
