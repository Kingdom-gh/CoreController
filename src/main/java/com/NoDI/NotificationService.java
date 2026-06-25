package com.NoDI;

public class NotificationService {
    private EmailService emailService = new EmailService();
    private SmsService smsService = new SmsService();

    public void sendNotifications(String msg, String type) {
        if (type.equals("gmail")) {
            sendGmailNotification(msg);
        } else if (type.equals("vmail")) {
            sendVmailNotification(msg);
        } else if (type.equals("sms")) {
            sendSmsNotification(msg);
        }
    }

    public void sendGmailNotification(String msg) {
        emailService.sendGmail(msg);
    }

    public void sendVmailNotification(String msg) {
        emailService.sendVmail(msg);
    }

    public void sendSmsNotification(String msg) {
        smsService.sendSms(msg);
    }

}
