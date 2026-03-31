package com.qa.pageobj;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Config_File.ConfigReader;

public class Agent_Resolving_the_issues_Fillter {
	WebDriver ldriver;
	WebDriverWait wait;

	public Agent_Resolving_the_issues_Fillter(WebDriver webDriver) {
		this.ldriver = webDriver;
		this.wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));
		PageFactory.initElements(ldriver, this);
	}

	@FindBy(xpath = "(//input[@type=\"checkbox\"])[4]")
	private WebElement Rejected_Section;
	
	
	public void Rejected_Sections() {
		
		Rejected_Section.click();

	}
}