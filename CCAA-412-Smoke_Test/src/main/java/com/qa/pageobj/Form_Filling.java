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

import com.qa.utils.ElementUtils;

public class Form_Filling {

	WebDriver ldriver;
	WebDriverWait wait;
	ElementUtils utils;

	public Form_Filling(WebDriver webDriver) {

		this.ldriver = webDriver;
		this.wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		PageFactory.initElements(ldriver, this);
		utils=new ElementUtils(webDriver);
	}

	@FindBy(xpath = "//i[@title='Edit']")
	private WebElement editButton;

	@FindBy(xpath = "//span[text()='Zoom']")
	private WebElement zoomButton;

	@FindBy(xpath = "//img[@title=\"GPC Explorer\"]")
	private WebElement gpcExplorer;

	@FindBy(xpath = "//span[text()='Mandatory']")
	private WebElement Click_Mandatory_fields;

	@FindBy(xpath = "(//button[@class='toggle ng-star-inserted'])[2]")
	private WebElement gpcItemsToggle;

	@FindBy(xpath = "//div[text()=' 11020000 - Positive Displacement Pumps ']")
	private WebElement pumpTypeOption;

	@FindBy(xpath = "//span[contains(@class,'cropper-face')]")
	WebElement cropMove;

	@FindBy(xpath = "//span[contains(@class,'point-se')]")
	WebElement resizeSE;

	@FindBy(xpath = "//img[@src=\"assets/icons/iAndV-explorer-icon.svg\"]")
	private WebElement ivExplorer;

	@FindBy(xpath = "(//button[@class='toggle ng-star-inserted'])[5]")
	private WebElement itemsToggle;

	@FindBy(xpath = "//div[contains(text(),'Baking Supplies')]")
	private WebElement typeOfItem;

	public static By Click_Items2 = By.xpath("(//button[@class='toggle ng-star-inserted'])[5]");

	public static By Click_Type_Of_Item = By.xpath("//div[text()=' 100502 - Baking Supplies - Other ']");

	public static By CLick_Ok2 = By.xpath("//button[text()='Ok']");

	@FindBy(xpath = "(//div[@class=\"image-block c-pointer\"])[1]")
	private WebElement Nutritional_Panel;

	@FindBy(xpath = "(//div[@_ngcontent-ng-c102892428])[9]")
	private WebElement Ingridents;

	@FindBy(xpath = "//textarea[@id='details-productNameEnglish']")
	private WebElement productNameEng;

	@FindBy(xpath = "//textarea[@id='details-productNameFrench']")
	private WebElement productNameFr;

	@FindBy(xpath = "//textarea[@id='details-variantEnglish']")
	private WebElement variantEng;

	@FindBy(xpath = "//span[contains(text(),'Add to Ingredients')]")
	By Add_to_Ingredients;

	@FindBy(xpath = "//span[contains(@class,'cropper-face')]")
	WebElement cropArea;

	@FindBy(xpath = "//textarea[@id='details-variantFrench']")
	private WebElement variantFr;

	@FindBy(xpath = "//textarea[@id='details-packSize']")
	private WebElement packSize;

	@FindBy(xpath = "//textarea[@id='details-shortDescriptionEn']")
	private WebElement shortDescEng;

	@FindBy(xpath = "//textarea[@id='details-shortDescriptionFr']")
	private WebElement shortDescFr;

	@FindBy(xpath = "//textarea[@id='details-brandNameEnglish']")
	private WebElement brandNameEng;

	@FindBy(xpath = "//textarea[@id='details-brandNameFrench']")
	private WebElement brandNameFr;

	@FindBy(xpath = "//p[text()=' Work Order Id ']")
	private WebElement Scroll_Order_ID;

	@FindBy(xpath = "//textarea[@id='nutrition-0-ingredientsEnglish']")
	private WebElement IngredientsEnglish;

	@FindBy(xpath = "//textarea[@id='details-functionalNameEnglish']")
	private WebElement functionalNameEng;

	@FindBy(xpath = "//button[text()='Ok']")
	private WebElement okButton;

	@FindBy(xpath = "//span[@class='tab-name nutrition-label ng-star-inserted']")
	WebElement nutritionAndIngredients;

	By cropContainer = By.cssSelector(".cropper-container");

	By cropBox = By.cssSelector(".cropper-crop-box");

	By moveArea = By.cssSelector(".cropper-face.cropper-move");

	By resizeSE2 = By.cssSelector(".cropper-point.point-se");

	By mark_Complete = By.xpath("//span[text()='Mark Complete']");

	@FindBy(xpath = "//textarea[@id='details-functionalNameFrench']")
	private WebElement functionalNameFr;

	@FindBy(xpath = "//input[@id='details-countryOfOrigin']")
	private WebElement countryOrigin;

	@FindBy(xpath = "//i[@title='Save']")
	private WebElement saveButton;

	@FindBy(xpath = "(//input[@type='checkbox'])[2]")
	private WebElement inProgressCheckbox;

	@FindBy(xpath = "//input[@placeholder='Search on Subscriber, GTIN, Sample Id, Work Order ID or GLN']")
	private WebElement enterProductIdField;

	@FindBy(xpath = "//p[text()='Scrape']")
	private WebElement Scape;

	@FindBy(xpath = "//h4[text()='Text OCR']")
	private WebElement Text_OCR;

	@FindBy(xpath = "//span[text()='Add to Ingredients ']")
	private WebElement Add_to_Ingredients_Allergen;

	@FindBy(xpath = "//p[text()=' Agent ']")
	private WebElement firstProduct;

	@FindBy(xpath = "//textarea[@id='nutrition-0-nutritionOtherTextEnglish']")
	private WebElement NutritionOtherTextEnglish;

	@FindBy(xpath = "//textarea[@id='details-subBrandNameEnglish']")
	private WebElement subBrandNameEng;

	@FindBy(xpath = "//textarea[@id='details-subBrandNameFrench']")
	private WebElement subBrandNameFr;

	@FindBy(xpath = "//span[text()='Product Details']")
	private WebElement Backtoproductd;

	@FindBy(xpath = "//span[text()='ECOM']")
	WebElement topBar;

	@FindBy(xpath = "//textarea[@id='details-netContentEnglish']")
	private WebElement netContentEng;

	@FindBy(xpath = "//textarea[@id='details-netContentFrench']")
	private WebElement netContentFr;

	@FindBy(xpath = "//textarea[@id=\"nutrition-0-ingredientsEnglish\"]")
	private WebElement InEnglish;

	@FindBy(xpath = "//textarea[@id=\"nutrition-0-ingredientsFrench\"]")
	private WebElement InFrench;

	@FindBy(id = "details-gpcCode")
	private WebElement gpcCode;

	@FindBy(id = "nutrition-0-nutritionOtherTextFrench")
	private WebElement NutritionOtherTextFrench;

	@FindBy(xpath = "//span[text()=' 10005767 - Beef - Prepared/Processed ']")
	private WebElement Beef_PreparedProcessed;

	@FindBy(xpath = "//p[text()='OCR RESULTS - Text']")
	private WebElement scrollToOCR;

	@FindBy(xpath = "//img[@class=\"crop-icon\"]")
	private WebElement cropIcon;

	@FindBy(xpath = "(//span[@class=\"tab-name product-detail-label ng-star-inserted\"])[2]")
	private WebElement click_loading_nutritions;

	@FindBy(xpath = "//span[text()='Add to Ingredients ']")
	private WebElement Scroll_to_add_Ingredients;

	@FindBy(xpath = "//textarea[@id='nutrition-0-ingredientsFrench']")
	private WebElement IngredientsFrench;

	@FindBy(xpath = "//span[text()='Mark Complete']")
	private WebElement markCompleteButton;

	@FindBy(xpath = "(//span[@class=\"mdc-tab-indicator\"])[5]")
	private WebElement NutritionIngredients;

	@FindBy(xpath = "(//div[@class=\"image-block c-pointer selected-image\"])[1]")
	private WebElement ClickNutrition;

	By resizeWest = By.cssSelector(".cropper-point.point-w"); // left side
	By resizeEast = By.cssSelector(".cropper-point.point-e"); // right side
	By resizeSouth = By.cssSelector(".cropper-point.point-s"); // bottom

	@FindBy(xpath = "(//div[@_ngcontent-ng-c102892428])[8]")
	private WebElement ClickIn;

	@FindBy(xpath = "(//img[@_ngcontent-ng-c102892428])[1]")
	private WebElement Nutrition;
	By nutritionBtn = By.xpath("(//div[@_ngcontent-ng-c102892428])[7]"); // update if needed
	By clickIn = By.xpath("//button[contains(text(),'Click In')]"); // update if needed

	By nutritionPanel = By.cssSelector(".cropper-crop-box"); // 🔥 MAIN PANEL

	@FindBy(xpath = "//button[text()='Ok']")
	private WebElement markOkButton;
	public WebElement getSave_Button()
	{
    return saveButton;
	}
	

	public void clickEdit() {
		wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
	}

	public void Zoom() {
		wait.until(ExpectedConditions.elementToBeClickable(zoomButton)).click();
	}

	public void clickGPC() throws InterruptedException {

		Thread.sleep(10000);

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(gpcExplorer)).click();
	}

	public void clickSelectItems() {
		wait.until(ExpectedConditions.elementToBeClickable(gpcItemsToggle)).click();
	}

	public void clickSelectPumpType() {
		wait.until(ExpectedConditions.elementToBeClickable(pumpTypeOption)).click();
	}

	public void clickIV() throws InterruptedException {

		Thread.sleep(9000);

		wait.until(ExpectedConditions.visibilityOf(ivExplorer));

		ivExplorer.click();
	}

	public void clickItems2() {
		wait.until(ExpectedConditions.elementToBeClickable(itemsToggle));
		itemsToggle.click();
	}
   
	public void clickTypeOfItem() {

		wait.until(ExpectedConditions.visibilityOf(typeOfItem));
		typeOfItem.click();
	}

	public void clickOk2() {
		wait.until(ExpectedConditions.elementToBeClickable(CLick_Ok2)).click();
	}

	public void Product_name_English(String text) {
		wait.until(ExpectedConditions.visibilityOf(productNameEng)).clear();
		productNameEng.sendKeys("Test");
	}

	public void Product_name_French(String text) {
		wait.until(ExpectedConditions.visibilityOf(productNameFr)).clear();
		productNameFr.sendKeys("Test");
	}

	public void variantEnglish(String text) {
		wait.until(ExpectedConditions.visibilityOf(variantEng)).clear();
		variantEng.sendKeys("Test");
	}

	public void variantFrench(String text) {
		wait.until(ExpectedConditions.visibilityOf(variantFr)).clear();
		variantFr.sendKeys("Test");
	}

	public void packSize(String text) {
		wait.until(ExpectedConditions.visibilityOf(packSize)).clear();
		packSize.sendKeys("Test");
	}

	public void English_ShortDescription(String text) {
		wait.until(ExpectedConditions.visibilityOf(shortDescEng)).clear();
		shortDescEng.sendKeys("Test");
	}

	public void French_shortDescription(String text) {
		wait.until(ExpectedConditions.visibilityOf(shortDescFr)).clear();
		shortDescFr.sendKeys("Test");
	}

	public void enterBrandNameEnglish(String text) {
		wait.until(ExpectedConditions.visibilityOf(brandNameEng)).clear();
		brandNameEng.sendKeys("Test");
	}

	public void enterBrandNameFrench(String text) {
		wait.until(ExpectedConditions.visibilityOf(brandNameFr)).clear();
		brandNameFr.sendKeys("Test");
	}

	public void enterFunctionalNameEnglish(String text) {
		wait.until(ExpectedConditions.visibilityOf(functionalNameEng)).clear();
		functionalNameEng.sendKeys("Test");
	}

	public void enterFunctionalNameFrench(String text) {
		wait.until(ExpectedConditions.visibilityOf(functionalNameFr)).clear();
		functionalNameFr.sendKeys("Test");
	}

	public void selectCountry() {
		wait.until(ExpectedConditions.visibilityOf(countryOrigin)).sendKeys("Canada", Keys.ENTER, Keys.ENTER);
	}

	public void enterSubBrandEnglish() {
		((JavascriptExecutor) ldriver).executeScript("arguments[0].scrollIntoView(true);", subBrandNameEng);
		subBrandNameEng.clear();
		subBrandNameEng.sendKeys("Test");
	}

	public void enterSubBrandFrench() {
		((JavascriptExecutor) ldriver).executeScript("arguments[0].scrollIntoView(true);", subBrandNameFr);
		subBrandNameFr.clear();
		subBrandNameFr.sendKeys("Test");
	}

	public void enterNetContentEnglish() {
		((JavascriptExecutor) ldriver).executeScript("arguments[0].scrollIntoView(true);", netContentEng);
		netContentEng.clear();
		netContentEng.sendKeys("Test");
	}

	public void enterNetContentFrench() {
		((JavascriptExecutor) ldriver).executeScript("arguments[0].scrollIntoView(true);", netContentFr);
		netContentFr.clear();
		netContentFr.sendKeys("Test");
	}

	public void clickSave() {

	utils.clickOnElement(ldriver,getSave_Button());
	}

	public void scrollToOCR() {
		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].scrollIntoView(true);", scrollToOCR);

	}

	public void scrollUpByAmount() {

		Actions actions = new Actions(ldriver);
		actions.scrollByAmount(0, -1000).perform();

	}

	public void nutritionAndIngredients() {

		WebElement element = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//span[text()='Nutrition & Ingredients']/parent::*")));

		((JavascriptExecutor) ldriver).executeScript("arguments[0].click();", element);
	}

	public void scrollUpUsingActions() {

		Actions act = new Actions(ldriver);
		act.scrollByAmount(0, -800).perform();
	}

	public void scrollUpPageIngredients() {

		WebElement scrollUpPageIngredients = ldriver
				.findElement(By.xpath("//span[text()='Add to Ingredients  / Allergen']"));

		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].scrollIntoView(true);", scrollUpPageIngredients);
	}

	public void clickOpenInNewWindow() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		WebElement zoom = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@title='Open in New Window']")));

		zoom.click();
		;
	}

	public void Click_Mandatory_fields() {

		Click_Mandatory_fields.click();
	}

	public void clickScape() throws InterruptedException {

		Thread.sleep(6000);
		wait.until(ExpectedConditions.visibilityOf(Scape));
		Scape.click();
	}

	public void click_loading_nutritions() throws InterruptedException {

		Thread.sleep(6000);
		wait.until(ExpectedConditions.visibilityOf(click_loading_nutritions));
		click_loading_nutritions.click();
	}

	public void clickTextOCR() {

		wait.until(ExpectedConditions.visibilityOf(Text_OCR));
		Text_OCR.click();
	}

	public void scrollANDclickGpcCode() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].scrollIntoView(true);", functionalNameFr);

	}

	public void clickNutritions() {

		wait.until(ExpectedConditions.visibilityOf(Nutrition));
		Nutrition.click();

	}

	public void cropIng() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));

		// ✅ Wait for cropper to load
		wait.until(ExpectedConditions.visibilityOfElementLocated(cropContainer));

		// ✅ Get elements
		WebElement move = wait.until(ExpectedConditions.elementToBeClickable(moveArea));
		WebElement resize = wait.until(ExpectedConditions.presenceOfElementLocated(resizeSE2));

		Actions actions = new Actions(ldriver);

		// =========================
		// 🔥 STEP 1: MOVE CROPPER
		// =========================
		actions.clickAndHold(move).moveByOffset(120, 60) // 🔁 adjust based on need
				.release().perform();
	}

	public void clickBeefPreparedProcessed() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf(Beef_PreparedProcessed));
		Beef_PreparedProcessed.click(); // click is better than sendKeys here

		Beef_PreparedProcessed.sendKeys(Keys.ENTER);
	}

	public void clickAddToIngredients() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		WebElement ClickIng = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Add to Ingredients ']")));

		ClickIng.click();

	}

	public void img2() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		WebElement img = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//div[@class=\"cropped-image-thumbnail-parent ng-star-inserted\"])[2]")));

		img.click();

//		WebElement img = wait
//				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//img[@_ngcontent-ng-c324543032])[4]")));
//
//		img.click();

	}

	public void img1() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		WebElement img = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//div[@class=\"cropped-image-thumbnail-parent ng-star-inserted\"])[1]")));

		img.click();

//		WebElement img = wait
//				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//img[@_ngcontent-ng-c324543032])[4]")));
//
//		img.click();

	}

	public void Select_view() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(driver -> driver.getWindowHandles().size() > 1);

		Set<String> Original_Window = ldriver.getWindowHandles();
		Iterator<String> iterator = Original_Window.iterator();
		String parent = iterator.next();
		String Child = iterator.next();
		ldriver.switchTo().window(Child);

		WebElement selectView = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Select Views']")));

		selectView.click();
	}

	public void Ingridents_panel() {
		wait.until(ExpectedConditions.elementToBeClickable(Ingridents)).click();
	}

	public void Click_nutrition() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		WebElement Click_Ing = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("(//div[@_ngcontent-ng-c1422255166=\"\"])[9]")));

		Click_Ing.click();

		WebDriverWait wait1 = new WebDriverWait(ldriver, Duration.ofSeconds(15));
		Actions actions = new Actions(ldriver);

		wait1.until(ExpectedConditions.visibilityOfElementLocated(cropContainer));

		// =========================
		// ✅ Step 3: Move to LEFT
		// =========================
		WebElement move = wait1.until(ExpectedConditions.elementToBeClickable(moveArea));

		actions.clickAndHold(move).moveByOffset(-300, 0) // 🔁 adjust if needed
				.release().perform();

		Thread.sleep(1000);

		// =========================
		// ✅ Step 4: Shrink RIGHT side
		// =========================
		WebElement east = wait1.until(ExpectedConditions.elementToBeClickable(resizeEast));

		actions.clickAndHold(east).moveByOffset(-250, 0) // 🔁 remove ingredients side
				.release().perform();

		Thread.sleep(1000);

		// =========================
		// ✅ Step 5: Adjust HEIGHT
		// =========================
		WebElement south = wait1.until(ExpectedConditions.elementToBeClickable(resizeSouth));

		actions.clickAndHold(south).moveByOffset(0, 100).release().perform();
	}

	public void cropNutrition() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));
		Actions actions = new Actions(ldriver);

		// ✅ Wait for cropper
		wait.until(ExpectedConditions.visibilityOfElementLocated(cropContainer));

		WebElement move = wait.until(ExpectedConditions.elementToBeClickable(moveArea));

		// =========================
		// 🔥 STEP 1: MOVE TO LEFT (Nutrition area)
		// =========================
		actions.clickAndHold(move).moveByOffset(-300, 0) // move LEFT
				.release().perform();

		Thread.sleep(1000);

		// =========================
		// 🔥 STEP 2: REDUCE RIGHT SIDE (remove brown area)
		// =========================
		WebElement east = ldriver.findElement(resizeEast);

		actions.clickAndHold(east).moveByOffset(-250, 0) // shrink width from right
				.release().perform();

		Thread.sleep(1000);

		// =========================
		// 🔥 STEP 3: ADJUST HEIGHT (optional)
		// =========================
		WebElement south = ldriver.findElement(resizeSouth);

		actions.clickAndHold(south).moveByOffset(0, 100) // increase height
				.release().perform();

		Thread.sleep(1000);
	}

	public void crop_Img() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		WebElement crop = wait.until(ExpectedConditions.elementToBeClickable(cropIcon));

		crop.click();

	}

	public void scrollToAddIngredients() {

		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].scrollIntoView(true);", Scroll_to_add_Ingredients);

	}

	public void Crop_icon() {

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		WebElement crop = wait.until(ExpectedConditions.elementToBeClickable(cropIcon));

		crop.click();
	}

	public void IngredientsEnglish() throws InterruptedException {

		IngredientsEnglish.clear();
		IngredientsEnglish.sendKeys("test");
	}

	public void IngredientsFrench() throws InterruptedException {

		IngredientsFrench.clear();
		IngredientsFrench.sendKeys("test");
	}

	public void clickNutritionAndIngredients() throws InterruptedException {

		WebElement clickNutritionAndIngredients = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("//span[@class=\"tab-name nutrition-label ng-star-inserted\"]")));

		clickNutritionAndIngredients.click();

	}

	public void MarkComplete() {

		WebElement markComplete = wait.until(ExpectedConditions.elementToBeClickable(mark_Complete));
		markComplete.click();

	}

	public void Enlish_Other_name() {

		NutritionOtherTextEnglish.clear();
		NutritionOtherTextEnglish.sendKeys("test");

	}

	public void InEnglish() {

		InEnglish.clear();
		InEnglish.sendKeys("test");

	}

	public void InFrench() {

		InFrench.clear();
		InFrench.sendKeys("test");
	}

	public void waitForCropper() {
		wait.until(ExpectedConditions.visibilityOf(cropArea));
		wait.until(ExpectedConditions.elementToBeClickable(cropArea));
	}

	public void jsClick(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].click();", element);
	}

	// ============================
	// CLICK VIEW METHODS
	// ============================

	// =========================
	// COMMON METHOD (REUSABLE)
	// =========================
	public void clickBoxByName(String string) {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));
		JavascriptExecutor js = (JavascriptExecutor) ldriver;

		WebElement box = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//div[normalize-space()='" + string + "']/preceding-sibling::div")));

		// Scroll into view
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", box);

		// Click using JS (avoids overlay issue)
		js.executeScript("arguments[0].click();", box);

		waitForCropper(); // wait after every click
	}

	public void French_Other_name() {

		NutritionOtherTextFrench.clear();
		NutritionOtherTextFrench.sendKeys("test");

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		WebElement attributes = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()=' ATTRIBUTES ']")));

		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].scrollIntoView();", attributes);
	}

	@FindBy(xpath = "(//div[@class='image-block c-pointer'])[1]")
	private WebElement nutritionMI;

	@FindBy(xpath = "(//div[@_ngcontent-ng-c1422255166=\"\"])[9]")
	private WebElement ingredientsEN;

	@FindBy(xpath = "(//div[@class=\"image-block c-pointer\"])[2]")
	private WebElement ingredientsFR;

	public void Nutrition_panel() {

		nutritionMI.click();
		JavascriptExecutor js = (JavascriptExecutor) ldriver;

		js.executeScript("let cropBox = document.querySelector('.cropper-crop-box');"
				+ "cropBox.style.width = arguments[0] + 'px';" + "cropBox.style.height = arguments[1] + 'px';");

	}

	public void ingredientsEN() {

		ingredientsEN.click();

		JavascriptExecutor js = (JavascriptExecutor) ldriver;

		js.executeScript("let cropBox = document.querySelector('.cropper-crop-box');"
				+ "cropBox.style.width = arguments[0] + 'px';" + "cropBox.style.height = arguments[1] + 'px';");

	}

	public void ingredientsFR() {

		ingredientsFR.click();

		JavascriptExecutor js = (JavascriptExecutor) ldriver;

		js.executeScript("let cropBox = document.querySelector('.cropper-crop-box');"
				+ "cropBox.style.width = arguments[0] + 'px';" + "cropBox.style.height = arguments[1] + 'px';");

	}

	public void MarkOk() {

		markOkButton.click();
	}

	public void Backtoproductd() {
		wait.until(ExpectedConditions.elementToBeClickable(Backtoproductd)).click();

	}

	public void clickOk() {

		utils.clickOnElement(ldriver, okButton);
	}

	public void scroll_Order_ID(String string) {

		JavascriptExecutor js = (JavascriptExecutor) ldriver;

		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));

		WebElement Scroll2 = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@id='details-functionalNameEnglish']")));

		// Scroll into view
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", Scroll2);

	}

}
