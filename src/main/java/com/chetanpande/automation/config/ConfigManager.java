package com.chetanpande.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads runtime configuration and exposes typed accessors.
 */
public final class ConfigManager {

    private static final String CONFIG_FILE = "config/config.properties";
    private static final Properties PROPERTIES = loadProperties();

    private ConfigManager() {
        // Utility class.
    }

    /**
     * Returns a required string property.
     *
     * @param key configuration key
     * @return configured value
     */
    public static String getString(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing required configuration key: " + key);
        }
        return value.trim();
    }

    /**
     * Returns an optional string property.
     *
     * @param key configuration key
     * @param defaultValue fallback value
     * @return configured value or fallback
     */
    public static String getString(String key, String defaultValue) {
        return PROPERTIES.getProperty(key, defaultValue).trim();
    }

    /**
     * Returns an integer property.
     *
     * @param key configuration key
     * @return configured integer
     */
    public static int getInt(String key) {
        return Integer.parseInt(getString(key));
    }

    /**
     * Returns a boolean property.
     *
     * @param key configuration key
     * @return configured boolean
     */
    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(getString(key));
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream inputStream = ConfigManager.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (inputStream == null) {
                throw new IllegalStateException("Unable to find configuration file: " + CONFIG_FILE);
            }
            properties.load(inputStream);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load configuration file: " + CONFIG_FILE, exception);
        }
    }
}
