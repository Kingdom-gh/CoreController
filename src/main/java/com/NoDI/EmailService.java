package com.NoDI;

public class EmailService {
    private GmailService gmailService = new GmailService();
    private VmailService vmailService = new VmailService();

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
