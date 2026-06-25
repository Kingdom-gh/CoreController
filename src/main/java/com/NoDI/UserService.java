package com.NoDI;

public class UserService {
    private NotificationService notificationService = new NotificationService();
    public void handleUserCreated(String msg, String type) {
        notificationService.sendNotifications(msg, type);
    }
}
