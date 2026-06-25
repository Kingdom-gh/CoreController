package com.DI;

public class UserService {
    private NotificationService notificationService;
    public UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    public void handleUserCreated(String msg, String type) {
        notificationService.sendNotifications(msg, type);
    }
}
