package com.example.loginapp;

public class User {
    private String userName;
    private String password;

    public User(String userName, String password) {
        // Regular expression pattern for validating an email format
        String email = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        // Check if username is too long
        if (userName.length() > 50) {
            throw new IllegalArgumentException("Username is too long, try something shorter");
        }

        // Check if username is a valid email address
        if (!userName.matches(email)) {
            throw new IllegalArgumentException("Please enter a valid Email as username");
        }

        // Check if password is too long
        if (password.length() > 12) {
            throw new IllegalArgumentException("Your password is too long, try a shorter one");
        }

        // Check if password is too short
        if (password.length() < 8) {
            throw new IllegalArgumentException("Your password is too short, add more characters");
        }

        // Flags used to verify password contains at least one digit and one symbol
        boolean symbolCheck = false;
        boolean digitCheck = false;

        // Allowed special symbols for the password
        String symbolOptions = "!@#$%^&*+-";

        // Loop through each character in the password
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) digitCheck = true;
            if (symbolOptions.indexOf(c) != -1) symbolCheck = true;
        }

        if (!digitCheck || !symbolCheck) {
            throw new IllegalArgumentException("Please enter a valid password");
        }

        this.userName = userName;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return userName + " " + password;
    }
}
