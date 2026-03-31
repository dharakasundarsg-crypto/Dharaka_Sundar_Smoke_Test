package com.qa.pageobj;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Rejected_Resolving_Issues {

	WebDriver ldriver;
	WebDriverWait wait;

	public Rejected_Resolving_Issues(WebDriver webDriver) {
		this.ldriver = webDriver;
		this.wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));
		PageFactory.initElements(ldriver, this);
	}


	@FindBy(xpath = "//textarea[@id=\"details-brandNameEnglish\"]")
	private WebElement Resolving_issues_content;
	
	@FindBy(xpath = "//span[contains(@class,'error-text') and contains(@class,'product-detail-label')]")
	private WebElement errorTab;
	
	@FindBy(xpath = "(//div[@class=\"dot menu-sec ng-star-inserted\"])[1]")
	private WebElement threeDots;
	
	@FindBy(xpath = "//span[normalize-space()='Resolve']")
	private WebElement resolveButton;
	
	@FindBy(xpath = "//div[@id='resolveError-0']")
	private WebElement resolvedcommentBox;
	
	@FindBy(xpath = "//button[normalize-space()='Resolve']")
	private WebElement resolveButton2;
	

	public void Resolving_issues_content() throws InterruptedException {
		
		Thread.sleep(4000);

		Resolving_issues_content.click();
	
		
		
	}
	public void Click_error() {

		errorTab.click();

	}
	
	public void threeDots() {

		threeDots.click();

	}
	public void resolveButton() {

		resolveButton.click();

	}
	
	public void resolvedcommentBox() {
		
		resolvedcommentBox.sendKeys("Resolved");
	}
	
	public void resolveButton2() {

		resolveButton2.click();

	}



}
