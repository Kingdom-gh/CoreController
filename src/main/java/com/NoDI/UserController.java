package com.NoDI;

public class UserController {
    private UserService userService = new UserService();

    public void createUser(String msg, String type) {
        System.out.println("User created with message: " + msg);
        userService.handleUserCreated(msg, type);
    }
}
