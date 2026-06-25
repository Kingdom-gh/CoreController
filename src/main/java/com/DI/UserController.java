package com.DI;

public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    public void createUser(String msg, String type) {
        System.out.println("User created with message: " + msg);
        userService.handleUserCreated(msg, type);
    }
}
