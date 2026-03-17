package classes;

import interfacees.NotificationService;

public class PushNotification implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Gửi push notification: " + message);
    }
}