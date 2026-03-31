package com.qa.pageobj;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ready_for_QA {

	WebDriver ldriver;
	WebDriverWait wait;

	public Ready_for_QA(WebDriver webDriver) {

		this.ldriver = webDriver;
		this.wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		PageFactory.initElements(ldriver, this);
	}

	@FindBy(xpath = "//span[text()='Ready for QC']")
	private WebElement Ready_for_QC;
	
	
	@FindBy(xpath = "//button[text()='Ok']")
	private WebElement Click_OK_Ready_for_QC;
	
	
	
	public void Ready_for_QC() {

		Ready_for_QC.click();

	}
	public void Click_OK_Ready_for_QC() {

		Click_OK_Ready_for_QC.click();

	}
}