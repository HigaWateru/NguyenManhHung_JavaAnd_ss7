package classes;

import interfacees.NotificationService;

public class SMSNotification implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Gửi SMS đến " + recipient + ": " + message);
    }
}

