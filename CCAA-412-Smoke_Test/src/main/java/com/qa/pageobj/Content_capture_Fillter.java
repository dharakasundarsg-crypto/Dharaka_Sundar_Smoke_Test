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

import com.qa.utils.DriverFactory;

import Config_File.ConfigReader;

public class Content_capture_Fillter extends DriverFactory {

	WebDriver ldriver;
	WebDriverWait wait;

	public Content_capture_Fillter(WebDriver webDriver) {
		this.ldriver = webDriver;
		this.wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));
		PageFactory.initElements(ldriver, this);
	}

	@FindBy(xpath = "(//input[@type=\"checkbox\"])[5]")
	private WebElement Ready_for_QA;

	@FindBy(xpath = "(//input[@type=\"checkbox\"])[5]")
	private WebElement uncheck_Ready_for_QA;

	@FindBy(xpath = "(//input[@type='checkbox'])[6]")
	private WebElement qaInProgressCheckbox;

	@FindBy(xpath = "(//td[@class=\"thumbnail w-120px\"])[1]")
	private WebElement Assing_me_product_1;

	@FindBy(xpath = "//span[text()='Assign to Me']")
	private WebElement btnAssignMe;

	@FindBy(xpath = "//button[text()='Ok']")
	private WebElement btnOk;

	@FindBy(xpath = "//input[@placeholder='Search on Subscriber, GTIN, Sample Id, Work Order ID or GLN']")
	private WebElement enterProductIdField2;

	@FindBy(xpath = "//p[text()=' contentcapture Qa ']")
	private WebElement firstProduct;

	@FindBy(xpath = "//span[text()='Reject']")
	private WebElement rejectBtn;

	public void Ready_for_QA() {

		Ready_for_QA.click();

	}

	public void Ready_for_QA_Assing_me() {

		Assing_me_product_1.click();
		btnAssignMe.click();
		btnOk.click();

	}

	public void Ready_for_QA_In_Progerss() {

		By Ready_QA_Progress = By
				.xpath("(//input[@type='checkbox'])[6]");

		WebElement elementRQA = wait.until(ExpectedConditions.presenceOfElementLocated(Ready_QA_Progress));
		elementRQA.click();
	}

	public void doubleClickOnProduct() {
		wait.until(ExpectedConditions.elementToBeClickable(firstProduct));
		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript(
				"arguments[0].dispatchEvent(new MouseEvent('dblclick', {bubbles:true, cancelable:true, view: window}));",
				firstProduct);
	}

	public void enterSampleId(String productId) {

		String sampleId = ConfigReader.get("sample_id");

		wait.until(ExpectedConditions.visibilityOf(enterProductIdField2));
		enterProductIdField2.clear();
		enterProductIdField2.sendKeys(sampleId, Keys.ENTER);
	}

	public void clickReject() {

		WebElement clickReject = wait.until(ExpectedConditions.elementToBeClickable(rejectBtn));
		clickReject.click();
	}

}