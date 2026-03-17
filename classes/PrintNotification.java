package classes;

import interfacees.NotificationService;

public class PrintNotification implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.println("In hóa đơn giấy: " + message);
    }
}