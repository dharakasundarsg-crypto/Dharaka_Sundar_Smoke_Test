package com.qa.base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class Base {

    private static WebDriver driver;

    public static WebDriver initializeBrowser(String browserName) {

        boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        if (browserName.equalsIgnoreCase("chrome")) {

            // ✅ MUST ADD THIS LINE

            ChromeOptions options = new ChromeOptions();

            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            prefs.put("profile.password_manager_leak_detection", false);

            options.setExperimentalOption("prefs", prefs);

            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--remote-allow-origins=*");

            // 🔥 Stability fixes
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");

            if (isHeadless) {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
                options.addArguments("--disable-gpu");
            }

            driver = new ChromeDriver(options);

        } else {
        	
        	driver=new FirefoxDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().deleteAllCookies();

        if (!isHeadless) {
            driver.manage().window().maximize();
        }

        return driver;
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static void navigateBack() {
        driver.navigate().back();
    }

    public static void refreshPage() {
        driver.navigate().refresh();
    }

    public static void close() {
        if (driver != null) {
            driver.quit();
        }
    }
}