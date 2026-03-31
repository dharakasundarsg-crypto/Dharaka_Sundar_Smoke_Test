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

public class Rejection_Add_Error {

	WebDriver ldriver;
	WebDriverWait wait;

	public Rejection_Add_Error(WebDriver webDriver) {
		this.ldriver = webDriver;
		this.wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));
		PageFactory.initElements(ldriver, this);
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

	@FindBy(xpath = "//span[text()='Reject']")
	private WebElement rejectBtn;

	@FindBy(xpath = "//button[normalize-space()='Ok']")
	private WebElement okBtn;

	@FindBy(xpath = "//textarea[@placeholder='Comments']")
	private WebElement commentsBox;

	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement submitBtn;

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

	public void clickReject() {

		WebElement clickReject = wait.until(ExpectedConditions.elementToBeClickable(rejectBtn));
		clickReject.click();
	}

	public void clickOk_Reject_btn() {

		WebElement clickOk_Reject_btn = wait.until(ExpectedConditions.elementToBeClickable(okBtn));
		clickOk_Reject_btn.click();
	}

	public void enterComments() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		WebElement comments = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@placeholder='Comments']")));

		comments.click();

		comments.sendKeys("Typing Error / Spelling mistake");
	}

	public void clickSubmit() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(submitBtn));

		submitBtn.click();
	}
}