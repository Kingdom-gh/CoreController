package com.DI;

public class EmailService {
    private GmailService gmailService;
    private VmailService vmailService;

    public EmailService(GmailService gmailService, VmailService vmailService) {
        this.gmailService = gmailService;
        this.vmailService = vmailService;
    }

    public void sendEmail(String msg, String type) {
        if (type.equals("gmail")) {
            sendGmail(msg);
        } else {
            sendVmail(msg);
        }
    }
    public void sendGmail(String msg) {
        gmailService.sendEmail(msg);
    }
    public void sendVmail(String msg) {
        vmailService.sendEmail(msg);
    }

}
