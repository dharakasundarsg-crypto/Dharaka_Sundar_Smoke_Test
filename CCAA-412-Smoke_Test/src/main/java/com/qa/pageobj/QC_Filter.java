package com.qa.pageobj;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class QC_Filter {

	WebDriver ldriver;
	WebDriverWait wait;

	public QC_Filter(WebDriver webDriver) {

		this.ldriver = webDriver;
		PageFactory.initElements(webDriver, this);
		wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
	}

	@FindBy(xpath = "(//input[@type=\"checkbox\"])[7]")
	private WebElement Ready_for_QC;

	@FindBy(xpath = "//span[text()='Assign to Me']")
	private WebElement btnAssignMe;

	@FindBy(xpath = "//button[text()='Ok']")
	private WebElement btnOk;

	@FindBy(xpath = "(//input[@type=\"checkbox\"])[8]")
	private WebElement QC_progress;

	@FindBy(xpath = "//p[text()=' Senior QC ']")
	private WebElement QCfirstProduct;
	
	
	@FindBy(xpath = "(//td[@class=\"thumbnail w-120px\"])[1]")
	private WebElement Click_On_Product;
	
	

	public void ready_for_QC() {

		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(Ready_for_QC));

		element.click();
	}

	public void Click_On_Product() {
		
		WebElement Click_on_Product = wait.until(ExpectedConditions.elementToBeClickable(Click_On_Product));

		Click_on_Product.click();		}
	public void Ready_for_QA_Assing_me() throws InterruptedException {
		btnAssignMe.click();
		btnOk.click();
		
		

	}

	public void QC_Progress() {

		WebElement element2 = wait.until(ExpectedConditions.elementToBeClickable(QC_progress));

		element2.click();
	}

	public void QCdoubleClickOnProduct() {
		wait.until(ExpectedConditions.elementToBeClickable(QCfirstProduct));
		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript(
				"arguments[0].dispatchEvent(new MouseEvent('dblclick', {bubbles:true, cancelable:true, view: window}));",
				QCfirstProduct);
	}

}