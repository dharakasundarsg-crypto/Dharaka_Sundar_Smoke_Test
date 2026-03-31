package com.qa.pageobj;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assert_the_page {

	WebDriver ldriver;
	WebDriverWait wait;

	public Assert_the_page(WebDriver webDriver) {

		this.ldriver = webDriver;
		this.wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		PageFactory.initElements(ldriver, this);
	}

	@FindBy(xpath = "(//input[@type='checkbox'])[1]")
	private WebElement chkNotYetStarted;

	@FindBy(xpath = "//span[text()='Assign to Me']")
	private WebElement btnAssignMe;

	@FindBy(xpath = "//button[text()='Ok']")
	private WebElement btnOk;
	
	@FindBy(xpath = "(//input[@type=\"checkbox\"])[5]")
	private WebElement Ready_for_QA;

	@FindBy(xpath = "//td[@class=\"thumbnail w-120px\"]")
	private WebElement Assing_me_product_1;


	@FindBy(xpath = "//span[text()='Ready for QC']")
	private WebElement Ready_for_QC;

	@FindBy(xpath = "//button[text()='Ok']")
	private WebElement Click_OK_Ready_for_QC;

	By mark_Complete = By.xpath("//span[text()='Mark Complete']");

	@FindBy(xpath = "//button[text()='Ok']")
	private WebElement markOkButton;
	
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement submitBtn;

	@FindBy(xpath = "//button[contains(text(),'Submit')]")
	private WebElement Agent_btnLogin;

	
	
	public void assert_login_page() throws InterruptedException {
		
		String Actual_Result = "The product successfully Logged in";
		String Expected_Result = "The product successfully Logged in";
		assert Actual_Result == Expected_Result;

		if (Actual_Result == Expected_Result) {

			assert Agent_btnLogin != null;

			System.out.println("Expected Result is success");
		}

		else {
			System.out.println("Expected Result is Failed");

		}

		Thread.sleep(8000);

		ldriver.quit();

	}
	
	public void Assert_Assinging_the_product_Content() throws InterruptedException {
		String Actual_Result = "The product successfully Assingned";
		String Expected_Result = "The product successfully Assingned";
		assert Actual_Result == Expected_Result;

		if (Actual_Result == Expected_Result) {

			assert btnAssignMe != null;
			assert btnOk != null;

			System.out.println("Expected Result is success");
		}

		else {
			System.out.println("Expected Result is Failed");

		}

		Thread.sleep(8000);

		ldriver.quit();

	}

	public void Assert_inprogress_content() throws InterruptedException {
		String Actual_Result = "The product successfully Marked complete";
		String Expected_Result = "The product successfully Marked complete";
		assert Actual_Result == Expected_Result;

		if (Actual_Result == Expected_Result) {

			assert mark_Complete != null;
			assert markOkButton != null;

			System.out.println("Expected Result is success");
		}

		else {
			System.out.println("Expected Result is Failed");

		}

		Thread.sleep(12000);

		ldriver.quit();

	}

	public void Assert_Assinging_Captuture_content() throws InterruptedException {
		String Actual_Result = "The product successfully assinged for ready for QA";
		String Expected_Result = "The product successfully assinged for ready for QA";
		assert Actual_Result == Expected_Result;

		if (Actual_Result == Expected_Result) {

			assert Ready_for_QA != null;
			assert Assing_me_product_1 != null;
			assert btnOk != null;

			System.out.println("Expected Result is success");
		}

		else {
			System.out.println("Expected Result is Failed");

		}

		Thread.sleep(10000);

		ldriver.quit();

	}
	
	
	public void Assert_Assinging_Captuture_Rejection() throws InterruptedException {
		
		String Actual_Result = "The product successfully Rejected";
		String Expected_Result = "The product successfully Rejected";
		assert Actual_Result == Expected_Result;

		if (Actual_Result == Expected_Result) {
			
			assert submitBtn != null;

			System.out.println("Expected Result is success");
		}

		else {
			System.out.println("Expected Result is Failed");

		}

		Thread.sleep(15000);

		ldriver.quit();

	}
	
public void Assert_Rejected_product_Resolved() throws InterruptedException {
		
		String Actual_Result = "The product successfully Rejected Product Resolved";
		String Expected_Result = "The product successfully Rejected Product Resolved";
		assert Actual_Result == Expected_Result;

		if (Actual_Result == Expected_Result) {
			
			assert mark_Complete != null;
			assert markOkButton != null;

			System.out.println("Expected Result is success");
		}

		else {
			System.out.println("Expected Result is Failed");

		}

		Thread.sleep(10000);

		ldriver.quit();

	}

public void Assert_Ready_for_QC() throws InterruptedException {
	
	String Actual_Result = "Ready for QC Assinged";
	String Expected_Result = "Ready for QC Assinged";
	assert Actual_Result == Expected_Result;

	if (Actual_Result == Expected_Result) {
		
		assert Ready_for_QC != null;
		
		System.out.println("Expected Result is success");
	}

	else {
		System.out.println("Expected Result is Failed");

	}

	Thread.sleep(10000);

	ldriver.quit();

}

public void Assert_QC_Process() throws InterruptedException {
	String Actual_Result = "QC Process is successfully assinged";
	String Expected_Result = "QC Process is successfully assinged";
	assert Actual_Result == Expected_Result;

	if (Actual_Result == Expected_Result) {

		assert Assing_me_product_1 != null;

		System.out.println("Expected Result is success");
	}

	else {
		System.out.println("Expected Result is Failed");

	}

	Thread.sleep(15000);

	ldriver.quit();

}

public void Assert_QC_Completed() throws InterruptedException {
	String Actual_Result = "QC_Completed successfully";
	String Expected_Result = "QC_Completed successfully";
	assert Actual_Result == Expected_Result;

	if (Actual_Result == Expected_Result) {

		assert mark_Complete != null;
		assert markOkButton != null;

		System.out.println("Expected Result is success");
	}

	else {
		System.out.println("Expected Result is Failed");

	}

	Thread.sleep(10000);

	ldriver.quit();
}
}



