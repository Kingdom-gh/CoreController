package com.DI;

public class NotificationService {
    private EmailService emailService;
    private SmsService smsService;

    public NotificationService(EmailService emailService, SmsService smsService) {
        this.emailService = emailService;
        this.smsService = smsService;
    }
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

