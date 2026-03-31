package com.qa.stepDef;

import java.time.Duration;

import org.checkerframework.checker.units.qual.cd;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.base.Base;
import com.qa.pageobj.Agent_Resolving_the_issues_Fillter;
import com.qa.pageobj.Assert_the_page;
import com.qa.pageobj.Check_Filter;
import com.qa.pageobj.Content_Capture_Login;
import com.qa.pageobj.Content_capture_Fillter;
import com.qa.pageobj.Form_Filling;
import com.qa.pageobj.Login_page;
import com.qa.pageobj.QC_Fill_form;
import com.qa.pageobj.QC_Filter;
import com.qa.pageobj.QC_Login;
import com.qa.pageobj.Ready_for_QA;
import com.qa.pageobj.Rejected_Resolving_Issues;
import com.qa.pageobj.Rejection_Add_Error;
import com.qa.utils.DriverFactory;

import io.cucumber.java.en.*;

public class StepDef extends Base {

	Login_page lp;
	Check_Filter cf;
	Assert_the_page ap;
	Form_Filling fml;
	Content_Capture_Login cp;
	Content_capture_Fillter cntfm;
	Rejection_Add_Error rje;
	Agent_Resolving_the_issues_Fillter Apg;
	Rejected_Resolving_Issues rs;
	Ready_for_QA rqa;
	QC_Login QC;
	QC_Filter QcF;
	QC_Fill_form FML;

	WebDriverWait wait;

	@Given("user Launch {string}")
	public void user_launch(String browser) {

		initializeBrowser(browser);

		lp = new Login_page(getDriver());
		cf = new Check_Filter(getDriver());
		ap = new Assert_the_page(getDriver());
		fml = new Form_Filling(getDriver());
		cp = new Content_Capture_Login(getDriver());
		cntfm = new Content_capture_Fillter(getDriver());
		rje = new Rejection_Add_Error(getDriver());
		Apg = new Agent_Resolving_the_issues_Fillter(getDriver());
		rs = new Rejected_Resolving_Issues(getDriver());
		rqa = new Ready_for_QA(getDriver());
		QC = new QC_Login(getDriver());
		QcF = new QC_Filter(getDriver());
		FML = new QC_Fill_form(getDriver());
	}

	@When("User Launch Url")
	public void user_launch_url() {
		getDriver().get("https://app-web-cont-cap-cca-modernqa.azurewebsites.net/dashboard");
	}

	@Then("enters {string} and {string} in the Agent signin page")
	public void enters_and_in_the_agent_signin_page(String username, String password) {

		lp.AenterUserName();
		lp.AenterPassword();
	}

	@Then("user click on signin button to login and validate")
	public void user_click_on_signin_button_to_login_and_validate() throws InterruptedException {

		lp.clickLoginButton();
		

	}
	
	@Then("Assert the Login page")
	public void Assert_the_Login_page() throws InterruptedException {

		ap.assert_login_page();

	}
	

	@When("click on not yet started")
	public void click_on_not_yet_started() {

		cf.clickNotYetStarted();

	}

	@When("Click on product")
	public void click_on_product() throws InterruptedException {

		Thread.sleep(3000);

		cf.clickProduct();
	}

	@When("Click on Assign me")
	public void click_on_assign_me() {

		cf.clickAssignMe();

		cf.clickAssignMeOk();
	}

	@Then("Assert the assinging page")
	public void assert_the_assinging_page() throws InterruptedException {

		ap.Assert_Assinging_the_product_Content();
	}

	@When("Click InProgress")
	public void click_in_progress() {

		cf.clickInProgress();
	}

	@When("User Enter {string}")
	public void user_enter(String string) {

		cf.enterSampleId(string);
	}

	@When("Double click on product")
	public void double_click_on_product() {

		cf.doubleClickOnProduct();
	}

	@When("Click on Edit")
	public void click_on_edit() {

		fml.clickEdit();

	}

	@When("Click Zoom")
	public void click_zoom() throws InterruptedException {

//		Thread.sleep(10000);
//
//		fml.img1();
//
//		Thread.sleep(5000);
//
//		fml.clickOpenInNewWindow();
//
//		String parentWindow = getDriver().getWindowHandle();
//
//		WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
//
//		Thread.sleep(5000);
//
//		fml.Select_view();
//
//		fml.Nutrition_panel();
//		fml.Crop_icon();
//
//		fml.ingredientsEN();
//		fml.Crop_icon();
//
//		fml.ingredientsFR();
//		fml.Crop_icon();
//
//		Thread.sleep(5000);
//
//		refreshPage();
//
//		getDriver().switchTo().window(parentWindow);
//
//		Thread.sleep(3000);
//
//		fml.click_loading_nutritions();
	}

	@When("Enter Short French Description {string}")
	public void enter_short_french_description(String string) {

		fml.French_shortDescription(string);
	}

	@When("Enter Short English Description {string}")
	public void enter_short_english_description(String string) {

		fml.English_ShortDescription(string);
	}

	@When("Enter pack {string}")
	public void enter_pack(String string) {

		fml.packSize(string);
	}

	@When("Enter Variant French {string}")
	public void enter_variant_french(String string) {

		fml.variantFrench(string);
	}

	@When("Enter Variant English {string}")
	public void enter_variant_english(String string) {

		fml.variantEnglish(string);
	}

	@When("Enter product French Name {string}")
	public void enter_product_french_name(String string) {
		fml.Product_name_French(string);
	}

	@When("Enter product English Name {string}")
	public void enter_product_english_name(String string) {

		fml.Product_name_English(string);
	}

	@When("Net content English")
	public void net_content_english() {

		fml.enterNetContentEnglish();
	}

	@When("Net content French")
	public void net_content_french() {
		fml.enterNetContentEnglish();
	}

	@When("Sub brand name english")
	public void sub_brand_name_english() {

		fml.enterSubBrandEnglish();
	}

	@When("Sub brand name French")
	public void sub_brand_name_french() {

		fml.enterSubBrandFrench();
	}

	@When("Enter Functional name English {string}")
	public void enter_functional_name_english(String string) {

		fml.enterFunctionalNameEnglish(string);
	}

	@When("Enter Functional name French {string}")
	public void enter_functional_name_french(String string) {

		fml.enterFunctionalNameFrench(string);
	}

	@When("Choose Global Product GPC")
	public void choose_global_product_gpc() throws InterruptedException {

		fml.clickGPC();
		fml.clickSelectItems();
		fml.clickSelectPumpType();
		fml.clickOk();
	}

	@When("Choose IV")
	public void Choose_IV() throws InterruptedException {
		fml.clickIV();
		fml.clickItems2();
		fml.clickTypeOfItem();
		fml.clickOk2();


	}

	@When("Enter Brand English {string}")
	public void enter_brand_english(String string) {

		fml.enterBrandNameEnglish(string);
		
	}

	@When("Enter Brand French {string}")
	public void enter_brand_french(String string) {

		fml.enterBrandNameFrench(string);
		
		fml.clickSave();
	}

	@When("Select Country")
	public void Select_Country() throws InterruptedException {
		fml.selectCountry();
		
		Thread.sleep(3000);
		
		fml.clickSave();
	}

	@When("click nutritions and ingredints")
	public void click_nutritions_and_ingredints() throws InterruptedException {

		fml.clickGPC();
		fml.clickSelectItems();
		fml.clickSelectPumpType();
		fml.clickOk();

		fml.clickIV();
		fml.clickItems2();
		fml.clickTypeOfItem();
		fml.clickOk2();

		fml.scrollUpByAmount();
		
		Thread.sleep(3000);

		fml.clickSave();
		
		Thread.sleep(5000);

		fml.nutritionAndIngredients();

		fml.IngredientsEnglish();

		fml.IngredientsFrench();
		 
		Thread.sleep(3000);

		fml.clickSave();
		


	}

	@And("Save and Mark complete")
	public void save_and_mark_complete() throws InterruptedException {

		Thread.sleep(20000);

		fml.MarkComplete();
		
		Thread.sleep(4000);
		
		fml.MarkOk();
	}

	@Then("Assert the in progress page")
	public void Assert_the_in_progress_page() throws InterruptedException {
		ap.Assert_inprogress_content();

	}

	@Then("user enters {string} and {string}")
	public void user_enters_and(String string, String string2) throws InterruptedException {

		cp.contentcaptureqaAenter_UserName();

		cp.contentcaptureqaAenter_Password();

		Thread.sleep(3000);

		cp.contentcaptureqaAclick_LoginButton();

	}

	@When("User Click on Ready for QA")
	public void user_click_on_ready_for_qa() throws InterruptedException {

		Thread.sleep(3000);

		cntfm.Ready_for_QA();
	}

	@When("User Assign Ready for QA")
	public void user_assign_ready_for_qa() throws InterruptedException {

		Thread.sleep(3000);

		cntfm.Ready_for_QA_Assing_me();

	}

	@Then("Assert the Capture_content")
	public void Assert_the_Capture_content() throws InterruptedException {
		ap.Assert_Assinging_Captuture_content();
	}

	@When("User click QA in progress")
	public void user_click_qa_in_progress() throws InterruptedException {

		Thread.sleep(3000);

		cntfm.Ready_for_QA_In_Progerss();

	}

	@When("QA_in_Enter_product_id {string}")
	public void qa_in_enter_product_id(String string) {

		cntfm.enterSampleId(string);

		cntfm.doubleClickOnProduct();
	}

	@Then("Click on Add error")
	public void click_on_add_error() throws InterruptedException {

		Thread.sleep(7000);

		rje.ADD_error();

		rje.clickErrorIcon();

		rje.Select_Error_Type();

		rje.Add_Error_Messege();

		rje.Click_Add_error();

	}

	@When("Reject it")
	public void reject_it() throws InterruptedException {

		Thread.sleep(6000);

		rje.clickReject();

		rje.clickOk_Reject_btn();

		rje.enterComments();

		rje.clickSubmit();

	}

	@Then("Assert the Rejection page")
	public void assert_the_rejection_page() throws InterruptedException {

		ap.Assert_Assinging_Captuture_Rejection();

	}

	@Then("Click on Reject section")
	public void click_on_reject_section() throws InterruptedException {

		Thread.sleep(3000);

		Apg.Rejected_Sections();
	}

	@Then("Reasolve the issues and mark complete")
	public void reasolve_the_issues_and_mark_complete() throws InterruptedException {

//		rs.Resolving_issues_content();
//
//		rs.Click_error();
//
//		rs.threeDots();
//
//		rs.resolveButton();
//
//		rs.resolvedcommentBox();
//
//		rs.resolveButton2();

		Thread.sleep(20000);

		fml.MarkComplete();

		fml.MarkOk();

	}

	@Then("Assert the Issue resolved")
	public void assert_the_issue_resolved() throws InterruptedException {

		ap.Assert_Rejected_product_Resolved();

	}

	@When("User Click on Ready for QA {string}")
	public void user_click_on_ready_for_qa2(String string) throws InterruptedException {

		Thread.sleep(3000);

		cntfm.Ready_for_QA();

		cntfm.Ready_for_QA_Assing_me();
	}

	@When("User Assign Ready for QA {string}")
	public void user_assign_ready_for_qa2(String string) throws InterruptedException {

		Thread.sleep(3000);

		cntfm.Ready_for_QA_In_Progerss();

	}

	@Then("mark complete Ready for ready QC")
	public void mark_complete_ready_for_ready_qc() throws InterruptedException {

		Thread.sleep(6000);

		rqa.Ready_for_QC();
		
		Thread.sleep(6000);


		rqa.Click_OK_Ready_for_QC();
	}
	
	@Then("Assert the page InCapture_progress_Ready_for_QC")
	public void Assert_the_page_InCapture_progress_Ready_for_QC() throws InterruptedException
	{
		ap.Assert_Ready_for_QC();
	}

	@Then("user enters QC Login {string} and {string}")
	public void user_enters_qc_login_and(String string, String string2) throws InterruptedException {

		QC.AenterUserName();
		QC.AenterPassword();

		Thread.sleep(4000);
		QC.clickLoginButton();
	}

	@When("User Click on Ready for QC")
	public void user_click_on_ready_for_qc() throws InterruptedException {

		Thread.sleep(6000);

		QcF.ready_for_QC();

	}

	@When("QC_in_Enter_product_id {string}")
	public void qc_in_enter_product_id(String string) {

		cf.enterSampleId(string);

	}

	@When("User Assign Ready for QC")
	public void user_assign_ready_for_qc() throws InterruptedException {

		
		QcF.Click_On_Product();
		

		QcF.Ready_for_QA_Assing_me();

	}

	@When("Click QC Progress")
	public void click_qc_progress() throws InterruptedException {

		Thread.sleep(3000);

		QcF.QC_Progress();
		QcF.QCdoubleClickOnProduct();

	}
	
   @And("Assert the QC Process")
   public void Assert_the_QC_Process() throws InterruptedException
   {
	   ap.Assert_QC_Process();
   }

	@When("Click on QC  Add error")
	public void click_on_qc_add_error() throws InterruptedException {

		FML.ADD_error();

		FML.clickErrorIcon();

		FML.Select_Error_Type();

		FML.Add_Error_Messege();

		FML.Click_Add_error();

		Thread.sleep(6000);

		
		
	}
	
	@When("Mark Complete")
	public void Mark_Complete() throws InterruptedException
	{
		Thread.sleep(4000);
		
		fml.MarkComplete();

		Thread.sleep(4000);

		fml.MarkOk();

	}
	
	@Then("assert the QC Complete")
	public void assert_the_QC_Complete() throws InterruptedException
	{
		ap.Assert_QC_Completed();
	}

}