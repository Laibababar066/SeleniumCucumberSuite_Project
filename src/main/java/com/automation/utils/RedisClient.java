// src/main/java/com/automation/utils/RedisClient.java
package com.automation.utils;

import redis.clients.jedis.Jedis;

public class RedisClient {

    // Using mock Redis for demonstration
    // In real project, you would connect to actual Redis server
    public static class MockRedis {
        private static java.util.HashMap<String, String> cache = new java.util.HashMap<>();

        static {
            // Initialize with test data
            cache.put("session_token_123", "standard_user");
            cache.put("session_token_456", "problem_user");
            cache.put("cart_standard_user", "Sauce Labs Backpack,Sauce Labs Bike Light");
        }

        public static void set(String key, String value) {
            cache.put(key, value);
        }

        public static String get(String key) {
            return cache.get(key);
        }

        public static void delete(String key) {
            cache.remove(key);
        }
    }

    public static void storeSession(String token, String username) {
        MockRedis.set("session_" + token, username);
        System.out.println("Stored session in Redis: " + token + " -> " + username);
    }

    public static String getUsernameBySession(String token) {
        String username = MockRedis.get("session_" + token);
        System.out.println("Retrieved from Redis: " + token + " -> " + username);
        return username;
    }

    // Test method
    public static void main(String[] args) {
        storeSession("test_token_789", "performance_glitch_user");
        System.out.println("Get username: " + getUsernameBySession("test_token_789"));
    }
}