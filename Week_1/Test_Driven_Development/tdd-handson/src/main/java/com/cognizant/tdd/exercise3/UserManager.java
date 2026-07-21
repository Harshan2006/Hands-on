package com.cognizant.tdd.exercise3;

public class UserManager {

    private NotificationService notificationService;

    public UserManager(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public String registerUser(String username) {
        return notificationService.sendNotification(username);
    }
}