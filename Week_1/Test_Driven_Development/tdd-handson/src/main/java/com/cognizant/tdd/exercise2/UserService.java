package com.cognizant.tdd.exercise2;

public class UserService {

    public boolean isValidUser(String username) {
        return username != null && !username.trim().isEmpty();
    }

    public String getApplicationName() {
        return "Cognizant TDD";
    }
}