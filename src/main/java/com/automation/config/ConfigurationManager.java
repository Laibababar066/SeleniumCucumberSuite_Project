// src/main/java/com/automation/config/ConfigurationManager.java
package com.automation.config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigurationManager {
    private static Properties properties = new Properties();

    static {
        try {
            InputStream input = ConfigurationManager.class.getClassLoader()
                    .getResourceAsStream("config.properties");
            if (input != null) {
                properties.load(input);
            } else {
                // Set default values if config file not found
                properties.setProperty("browser", "chrome");
                properties.setProperty("base.url", "https://www.saucedemo.com");
                properties.setProperty("timeout", "10");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}