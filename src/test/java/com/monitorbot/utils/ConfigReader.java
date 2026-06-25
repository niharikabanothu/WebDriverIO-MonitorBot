package com.monitorbot.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties props = new Properties();

    static {
        try {
            props.load(new FileInputStream("src/test/resources/config.properties"));
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key)  { return props.getProperty(key); }
    public static String getBrowser()     { return props.getProperty("browser", "chrome"); }
    public static String getBaseUrl()     { return props.getProperty("base.url"); }
    public static String getApiUrl()      { return props.getProperty("api.url"); }
    public static boolean isHeadless()    { return Boolean.parseBoolean(props.getProperty("headless", "false")); }
}
