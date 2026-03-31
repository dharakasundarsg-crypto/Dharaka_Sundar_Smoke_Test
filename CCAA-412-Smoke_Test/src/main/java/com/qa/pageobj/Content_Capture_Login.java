package com.qa.pageobj;

import java.time.Duration;

import javax.lang.model.element.Element;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.utils.ElementUtils;

public class Content_Capture_Login {

	WebDriver ldriver;
	WebDriverWait wait;

	public Content_Capture_Login(WebDriver webDriver) {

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

	@FindBy(xpath = "//span[text()='A']")
	private WebElement btnA;

	@FindBy(xpath = "//span[text()='Logout']")
	private WebElement Logout;

	@FindBy(xpath = "//button[text()='Ok']")
	private WebElement Logout_Ok;
	

	public void contentcaptureqaAenter_UserName() {

		wait.until(ExpectedConditions.visibilityOf(txtUserName));
		txtUserName.clear();
		txtUserName.sendKeys("contentcaptureqa@gmail.com");
	}

	public void contentcaptureqaAenter_Password() {

		wait.until(ExpectedConditions.visibilityOf(txtPassword));
		txtPassword.clear();
		txtPassword.sendKeys("Agent@123");
	}

	public void contentcaptureqaAclick_LoginButton() throws InterruptedException {

		wait.until(ExpectedConditions.elementToBeClickable(btnLogin));
		btnLogin.click();
	}

}
