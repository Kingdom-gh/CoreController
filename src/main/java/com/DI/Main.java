package com.DI;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        UserController userController = new UserController(
            new UserService(
                    new NotificationService(
                            new EmailService(
                                    new GmailService(),
                                    new VmailService()
                            ),
                            new SmsService()
                    )
            )
        );
        userController.createUser("Welcome to our service!", "gmail");
    }
}