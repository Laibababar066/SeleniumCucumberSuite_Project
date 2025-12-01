// src/main/java/com/automation/utils/DBConnection.java
package com.automation.utils;

import java.util.HashMap;
import java.util.Map;

public class DBConnection {

    // Mock database - using HashMap instead of real DB
    private static final Map<String, Map<String, String>> mockDatabase = new HashMap<>();

    static {
        // Initialize with test data
        Map<String, String> standardUser = new HashMap<>();
        standardUser.put("username", "standard_user");
        standardUser.put("password", "secret_sauce");
        standardUser.put("status", "active");
        mockDatabase.put("standard_user", standardUser);

        Map<String, String> lockedUser = new HashMap<>();
        lockedUser.put("username", "locked_out_user");
        lockedUser.put("password", "secret_sauce");
        lockedUser.put("status", "locked");
        mockDatabase.put("locked_out_user", lockedUser);

        Map<String, String> problemUser = new HashMap<>();
        problemUser.put("username", "problem_user");
        problemUser.put("password", "secret_sauce");
        problemUser.put("status", "active");
        mockDatabase.put("problem_user", problemUser);

        Map<String, String> perfUser = new HashMap<>();
        perfUser.put("username", "performance_glitch_user");
        perfUser.put("password", "secret_sauce");
        perfUser.put("status", "active");
        mockDatabase.put("performance_glitch_user", perfUser);
    }

    public static String getPasswordByUsername(String username) {
        Map<String, String> userData = mockDatabase.get(username);
        return userData != null ? userData.get("password") : null;
    }

    public static Map<String, String> getUserCredentials(String username) {
        return mockDatabase.get(username);
    }

    public static boolean isUserLocked(String username) {
        Map<String, String> userData = mockDatabase.get(username);
        return userData != null && "locked".equals(userData.get("status"));
    }

    public static Connection getConnection() {
        // Return mock connection for compatibility
        return new Connection();
    }

    // Mock Connection class
    public static class Connection {
        public void close() {
            // Mock close method
        }
    }

    // Test method
    public static void main(String[] args) {
        System.out.println("=== Mock Database Test ===");
        System.out.println("Password for standard_user: " + getPasswordByUsername("standard_user"));
        System.out.println("Is locked_out_user locked? " + isUserLocked("locked_out_user"));
        System.out.println("Full data for problem_user: " + getUserCredentials("problem_user"));
    }
}