package pages;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class DeliveryboyPage {
	public WebDriver driver;
	PageUtility pageutilityref = new PageUtility();

	public DeliveryboyPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//i[@class='fas fa-edit']//preceding::a[text()=' New']")WebElement newDeliveryboy;
	@FindBy(id = "name")WebElement deliveryboyName;
	@FindBy(id = "email")WebElement deliveryboyEmail;
	@FindBy(id = "phone")WebElement deliveryboyPhone;
	@FindBy(id = "address")WebElement deliveryboyAddress;
	@FindBy(id = "username")WebElement deliveryboyUsername;
	@FindBy(id = "password")WebElement deliveryboyPassword;
	@FindBy(xpath = "//button[@class='btn btn-danger']")WebElement deliverySaveButton;
	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")WebElement deliveryBoyAlert;

	@FindBy(xpath = "//a[text()=' Search']")WebElement deliverysearch;
	@FindBy(id = "un")WebElement searchDeliveryboyName;
	@FindBy(id = "ut")WebElement searchDeliveryboyEmail;
	@FindBy(id= "ph")WebElement searchDeliveryboyPhonenumber;
	@FindBy(xpath = "//button[@name='Search']")WebElement deliveryboySearchButton;
	@FindBy(xpath = "//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement deliveryboySearchresult;
	
	public DeliveryboyPage clickNewDeliveryboy() {
		newDeliveryboy.click();
		return this;

	}

	public DeliveryboyPage enterDeliveryboyName(String deliveryBoyName) {
		deliveryboyName.sendKeys(deliveryBoyName);
		return this;

	}

	public DeliveryboyPage enterDeliveryboyEmail(String deliveryBoyEmail) {
		deliveryboyEmail.sendKeys(deliveryBoyEmail);
		return this;

	}

	public DeliveryboyPage enterDeliveryboyPhonenumber(String deliveryBoyPhoneNumber) {
		deliveryboyPhone.sendKeys(deliveryBoyPhoneNumber);
		return this;
	}

	public DeliveryboyPage enterDeliveryboyAddress(String deliveryBoyAddress) {
		deliveryboyAddress.sendKeys(deliveryBoyAddress);
		return this;
	}

	public DeliveryboyPage enterDeliveryboyUsername(String deliveryBoyUsername) {
		deliveryboyUsername.sendKeys(deliveryBoyUsername);
		return this;
	}

	public DeliveryboyPage enterDeliveryboyPassword(String deliveryBoyPassword) {
		deliveryboyPassword.sendKeys(deliveryBoyPassword);
		return this;
	}


	public DeliveryboyPage saveButton() {
		
		//pageutilityref.scrollToElement();
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,350)");
		//deliverySaveButton.click();	
	    js.executeScript("arguments[0].click();", deliverySaveButton);
		return this;
		
	}

	public Boolean alertBoxDisplayed() {
		return deliveryBoyAlert.isDisplayed();

	}

	public DeliveryboyPage clickDeliveryboySearch() {
		deliverysearch.click();
		return this;

	}

	public DeliveryboyPage enterSearchDeliveryBoyName(String deliveryboySearchName) {
		searchDeliveryboyName.sendKeys(deliveryboySearchName);
		return this;
	}

	public DeliveryboyPage enterSearchDeliveryBoyEmail(String deliveryboySearchEmail) {
		searchDeliveryboyEmail.sendKeys(deliveryboySearchEmail);
		return this;
	}

	public DeliveryboyPage enterSearchDeliveryBoyPhoneNumber(String deliveryboySearchPhone) {
		searchDeliveryboyPhonenumber.sendKeys(deliveryboySearchPhone);
		return this;
	}

	public DeliveryboyPage enterSearchButton() {
		deliveryboySearchButton.click();
		return this;
	}

	public String getSearchResult() {
		String searchResultName = deliveryboySearchresult.getText();
		return searchResultName;

	}

}
