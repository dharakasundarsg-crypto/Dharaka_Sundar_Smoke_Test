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

public class Login_page {

	WebDriver ldriver;
	WebDriverWait wait;

	public Login_page(WebDriver webDriver) {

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

	public void clickLoginButton() {

		wait.until(ExpectedConditions.elementToBeClickable(btnLogin));
		btnLogin.click();
	}

	public void AenterUserName() {

		wait.until(ExpectedConditions.visibilityOf(txtUserName));
		txtUserName.clear();
		txtUserName.sendKeys("agent@gmail.com");
	}

	public void AenterPassword() {

		wait.until(ExpectedConditions.visibilityOf(txtPassword));
		txtPassword.clear();
		txtPassword.sendKeys("Agent@123");
	}

	public void A() {

		wait.until(ExpectedConditions.visibilityOf(btnA));
		btnA.click();
	}

	public void Logout() {

		wait.until(ExpectedConditions.visibilityOf(Logout));
		Logout.click();
	}

	public void AclickLoginButton() throws InterruptedException {

		Thread.sleep(6000);

		wait.until(ExpectedConditions.elementToBeClickable(btnLogin));
		btnLogin.click();
	}

	public void AclickLoginButtonOk() throws InterruptedException {

		Thread.sleep(6000);

		wait.until(ExpectedConditions.elementToBeClickable(Logout_Ok));
		Logout_Ok.click();
	}
}
