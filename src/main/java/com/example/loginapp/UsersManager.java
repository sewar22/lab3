package com.example.loginapp;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class UsersManager {

    private ArrayList<User> users = new ArrayList<>();

    public UsersManager() {
        loadUsersFromFile();
    }

    private void loadUsersFromFile() {
        try {
            InputStream input = getClass().getResourceAsStream("/Users.txt");
            if (input == null) {
                System.out.println("Could not find Users.txt in resources!");
                return;
            }

            Scanner scanner = new Scanner(input);

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine().trim();

                // דילוג על שורות ריקות
                if (line.isEmpty()) continue;

                // פיצול לשני חלקים בלבד
                String[] parts = line.split("\\s+");

                if (parts.length != 2) {
                    System.out.println("Skipping invalid line (not 2 fields): " + line);
                    continue;
                }

                String username = parts[0];
                String password = parts[1];

                try {
                    // יצירת User תזרוק IllegalArgumentException אם לא תקין
                    User u = new User(username, password);
                    users.add(u);
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping invalid user: " + e.getMessage());
                }
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error loading Users.txt: " + e.getMessage());
        }
    }

    public boolean isValid(String username, String password) {

        System.out.println("---- Checking Login ----");
        System.out.println("INPUT username=" + username + " | password=" + password);

        for (User u : users) {

            System.out.println("CHECK -> " + u.getUserName() + " | " + u.getPassword());

            if (u.getUserName().equals(username) &&
                    u.getPassword().equals(password)) {

                System.out.println("MATCH FOUND!");
                return true;
            }
        }

        System.out.println("NO MATCH FOUND");
        return false;
    }
}
