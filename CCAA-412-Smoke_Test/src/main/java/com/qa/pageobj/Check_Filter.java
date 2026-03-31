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
import com.qa.utils.ElementUtils;

import Config_File.ConfigReader;

public class Check_Filter extends DriverFactory {

	WebDriver ldriver;
	WebDriverWait wait;
	ElementUtils eu;

	public Check_Filter(WebDriver webDriver) {
		this.ldriver = webDriver;
		eu = new ElementUtils(webDriver);
		this.wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));
		PageFactory.initElements(ldriver, this);
	}

	@FindBy(xpath = "(//input[@type='checkbox'])[1]")
	private WebElement chkNotYetStarted;

	@FindBy(xpath = "//span[text()='Assign to Me']")
	private WebElement btnAssignMe;

	@FindBy(xpath = "//button[text()='Ok']")
	private WebElement btnOk;


	@FindBy(xpath = "(//input[@type='checkbox'])[2]")
	private WebElement inProgressCheckbox;

	@FindBy(xpath = "//input[@placeholder='Search on Subscriber, GTIN, Sample Id, Work Order ID or GLN']")
	private WebElement enterProductIdField;

	@FindBy(xpath = "//p[text()=' Agent ']")
	private WebElement firstProduct;

	public void clickNotYetStarted() {
		WebElement notYet = wait.until(ExpectedConditions.visibilityOf(chkNotYetStarted));
		((JavascriptExecutor) ldriver).executeScript("arguments[0].click();", notYet);
	}

	public void clickProduct() {

		WebElement product = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//td[@class=\"thumbnail w-120px\"])[1]")));
		//String SampleID = ldriver.findElement(By.xpath("//div[@class=\"image-details ng-star-inserted\"]/span[1]"))
			//	.getText();
		//eu.WriteToPropertyFile("sample_id", SampleID);
		product.click();
	}

	public void scrollToAwaiting() {

		WebElement scrollToAwaiting = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Awaiting For Reload']")));

		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].scrollIntoView(true);", scrollToAwaiting);
	}

	public void Clickrow2() {

		WebElement Clickrow2 = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class=\"ng-star-inserted\"]")));

		Clickrow2.click();
	}

	@FindBy(xpath = "//div[@title='Open in New Window']")
	WebElement openInNewWindow;

	public void scrollToProductrow2() {

		WebElement product = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='1772032244322']")));

		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].scrollIntoView(true);", product);
	}

	public void scrollToProductrow1() {

		WebElement product = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='1772032244322']")));

		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].scrollIntoView(true);", product);
	}

	public void clickAssignMe() {

		wait.until(ExpectedConditions.elementToBeClickable(btnAssignMe));
		btnAssignMe.click();
	}

	public void clickAssignMeOk() {

		wait.until(ExpectedConditions.elementToBeClickable(btnOk));
		btnOk.click();
	}

	public void clickInProgress() {
		wait.until(ExpectedConditions.elementToBeClickable(inProgressCheckbox));
		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].click();", inProgressCheckbox);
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

		wait.until(ExpectedConditions.visibilityOf(enterProductIdField));
		enterProductIdField.clear();
		enterProductIdField.sendKeys(sampleId, Keys.ENTER);
	}

}