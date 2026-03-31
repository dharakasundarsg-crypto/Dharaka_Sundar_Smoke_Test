package com.qa.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtils {

	WebDriver ldriver;
	static WebDriverWait wait;
	public static long EXPLICIT_WAIT_IN_SECONDS = 30;

	public ElementUtils(WebDriver rdriver) {
		this.ldriver = rdriver;
	}

	public WebElement waitForElement(WebDriver rdriver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(rdriver, Duration.ofSeconds(EXPLICIT_WAIT_IN_SECONDS));
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public void clickOnElement(WebDriver rdriver, WebElement element) {
		WebElement webelement = waitForElement(rdriver, element);
		webelement.click();
	}

	public void typeIntoElement(WebDriver rdriver, String text, WebElement element) {
		WebElement webelement = waitForElement(rdriver, element);
		webelement.clear();
		webelement.sendKeys(text);
	}
	public static void wait_for_visibilityOf_element(WebDriver rdriver,WebElement element)
	{
		wait = new WebDriverWait(rdriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
        
		
	}
	public void WriteToPropertyFile(String key, String updatedValue) {

		// Path to the property file
		String filePath = ".Config_File/config.properties";

		// Key to be updated
		String keyToUpdate = key;

		// New value for the key
		String newValue = updatedValue;
		// Update the property file
		updatePropertyValue(filePath, keyToUpdate, newValue);
	}
	public static void updatePropertyValue(String filePath, String key, String newValue) {
		Properties properties = new Properties();
		InputStream input = null;
		OutputStream output = null;

		try {
			// Load the existing properties from the file
			input = new FileInputStream(filePath);
			properties.load(input);

			// Update the value for the specified key
			properties.setProperty(key, newValue);

			// Save the updated properties to the file
			output = new FileOutputStream(filePath);
			properties.store(output, null);

			System.out.println("Property value updated successfully.");

		} catch (IOException io) {
			io.printStackTrace();
		} finally {
			if (input != null) {
				try {
					input.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (output != null) {
				try {
					output.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}

	}

	
}