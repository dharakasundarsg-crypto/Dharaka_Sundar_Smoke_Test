package com.qa.pageobj;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class QC_Fill_form {
	WebDriver ldriver;
	WebDriverWait wait;

	public QC_Fill_form(WebDriver webDriver) {

		this.ldriver = webDriver;
		PageFactory.initElements(webDriver, this);
		wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
	}

	
	@FindBy(xpath = "//textarea[@id='details-brandNameEnglish']")
	private WebElement Click_Error_Content;

	@FindBy(xpath = "//span[contains(@class,'error-text') and contains(@class,'product-detail-label')]")
	private WebElement errorTab;

	@FindBy(xpath = "//select[@class='ng-pristine ng-valid ng-touched']")
	private WebElement Click_error_select;

	@FindBy(xpath = "//div[@placeholder=\"Notes\"]")
	private By Add_error_messege;

	@FindBy(xpath = "//button[text()='Add Error']")
	private WebElement addErrorBtn;

	
		
public void ADD_error() {
	WebElement element = wait.until(ExpectedConditions.elementToBeClickable(Click_Error_Content));
	element.click();
}

public void clickErrorIcon() {
	WebElement element = wait.until(ExpectedConditions.elementToBeClickable(errorTab));
	element.click();
}

public void Select_Error_Type() {

	WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

	WebElement dropdown = wait.until(ExpectedConditions
			.elementToBeClickable(By.xpath("//span[normalize-space()='Select Error Type']/following::select[1]")));

	Select select = new Select(dropdown);

	select.selectByVisibleText("Typing Error / Spelling");
}

public void Add_Error_Messege() {
	WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

	WebElement Add_Error_Messege = wait
			.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id=\"validationMessage\"]")));

	Add_Error_Messege.sendKeys("Spelling Mistake");
}

public void Click_Add_error() {

	WebElement element = wait.until(ExpectedConditions.elementToBeClickable(addErrorBtn));
	element.click();
}
}
