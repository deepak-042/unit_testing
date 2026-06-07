package com.deepak.testing_demo.Service;

public class PasswordValidator {
    public void validate(String password) {
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long");
        }
        if (!password.matches(".*\\d.*")) {
            throw new IllegalStateException("Password must contain at least one digit");
        }
    }
}
