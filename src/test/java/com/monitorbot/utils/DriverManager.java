package com.monitorbot.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.*;

public class DriverManager {
    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    public static WebDriver getDriver() { return driverThread.get(); }

    public static void initDriver(String browser, boolean headless) {
        WebDriver driver;
        if ("firefox".equalsIgnoreCase(browser)) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions opts = new FirefoxOptions();
            if (headless) opts.addArguments("--headless");
            driver = new FirefoxDriver(opts);
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions opts = new ChromeOptions();
            if (headless) opts.addArguments("--headless", "--no-sandbox", "--disable-dev-shm-usage");
            driver = new ChromeDriver(opts);
        }
        driver.manage().window().maximize();
        driverThread.set(driver);
    }

    public static void quitDriver() {
        if (driverThread.get() != null) { driverThread.get().quit(); driverThread.remove(); }
    }
}
