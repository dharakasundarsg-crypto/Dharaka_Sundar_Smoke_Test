package com.qa.utils;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import Config_File.ConfigReader;

public class DriverFactory {

	private static WebDriver driver = null;

	public static String initializeBrowser(String browserName) {

		boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", "false"));

		if (browserName.equalsIgnoreCase("chrome")) {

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

			if (isHeadless) {
				options.addArguments("--headless=new");
				options.addArguments("--window-size=1920,1080");
				options.addArguments("--disable-gpu");
			}

			driver = new ChromeDriver(options);
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		if (!isHeadless) {
			driver.manage().window().maximize();
		}

		return browserName;

	}

	public static WebDriver getDriver() {
		return driver;
	}

	public static void Navigate_Back() {

		driver.navigate().back();
	}

	public static void close() {

		driver.close();
	}

	// public static void closeBrowser() {
	// if (driver != null) {
	// driver.quit();
	// }
	// }
}