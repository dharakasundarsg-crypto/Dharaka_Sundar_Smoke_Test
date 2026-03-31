package com.qa.pageobj;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class QC_Login {


	WebDriver ldriver;
	WebDriverWait wait;

	public QC_Login(WebDriver webDriver) {

		this.ldriver = webDriver;
		PageFactory.initElements(webDriver, this);
		wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
	}

	@FindBy(xpath = "//input[@placeholder='Email']")
	private WebElement txtUserName;

	@FindBy(xpath = "//input[@placeholder='Password']")
	private WebElement txtPassword;

	@FindBy(xpath = "//button[contains(text(),'Submit')]")
	private WebElement btnLogin;
	
	public void clickLoginButton() {

		wait.until(ExpectedConditions.elementToBeClickable(btnLogin));
		btnLogin.click();
	}

	public void AenterUserName() {

		wait.until(ExpectedConditions.visibilityOf(txtUserName));
		txtUserName.clear();
		txtUserName.sendKeys("gs1seniorqc@gmail.com");
	}

	public void AenterPassword() {

		wait.until(ExpectedConditions.visibilityOf(txtPassword));
		txtPassword.clear();
		txtPassword.sendKeys("Agent@123");
	}


}
