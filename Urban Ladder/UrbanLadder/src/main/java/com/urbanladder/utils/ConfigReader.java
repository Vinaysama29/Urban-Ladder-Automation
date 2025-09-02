package com.urbanladder.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try {
            properties = new Properties();
            FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE_PATH);
            properties.load(fileInputStream);
            fileInputStream.close();
            System.out.println("Configuration properties loaded successfully");
        } catch (IOException e) {
            System.out.println("Failed to load configuration properties: " + e.getMessage());
            throw new RuntimeException("Configuration file not found", e);
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            System.out.println("Property not found for key: " + key);
        }
        return value;
    }

    public static String getBrowser() {
        return getProperty("browser");
    }

    public static String getAppUrl() {
        return getProperty("appURL");
    }

    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }

    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait"));
    }

    public static int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }

    public static String getTestDataFile() {
        return getProperty("test.data.file");
    }

    public static String getSheet() {
        return getProperty("test.data.sheet");
    }

    public static String getExtentReportPath() {
        return getProperty("extent.report.path");
    }

    public static String getScreenshotPath() {
        return getProperty("screenshot.path");
    }

    public static String getExtentReportPathScreenshot() {
        return getProperty("extent.screenshot.path");
    }

    public static String getVideoRecordingPath() {
        return getProperty("video.recording.path");
    }

    public static String getUserEmail() {
        return getProperty("user.email");
    }

    public static String getUserPassword() {
        return getProperty("user.password");
    }
}
