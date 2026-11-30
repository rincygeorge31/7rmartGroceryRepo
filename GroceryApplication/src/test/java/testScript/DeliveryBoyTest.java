package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainProject.Base;
import pages.DeliveryboyPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class DeliveryBoyTest extends Base {
	
	HomePage home;
	DeliveryboyPage delivery;
	
	
	@Test(description="Admin is adding new delivery user details")
	public void addNewDeliverBoyDetails() throws IOException {

		LoginPage loginPage = new LoginPage(driver);
		
		String loginUsername = ExcelUtility.readStringData(0, 0, "loginData");
		String loginPassword = ExcelUtility.readStringData(0, 1, "loginData");

		loginPage.enterUsername(loginUsername).enterPassword(loginPassword);
		
		home = loginPage.enterSubmit();
		delivery= home.clickmanageDeliveryMoreInfo();
		
			
		String deliveryName = ExcelUtility.readStringData(0, 0, "deliveryboyDetails");
		String deliveryEmail = ExcelUtility.readStringData(0, 1, "deliveryboyDetails");
		String deliveryPhonenumber = ExcelUtility.readIntegerData(0, 2, "deliveryboyDetails");
		String deliveryAddress = ExcelUtility.readStringData(0, 3, "deliveryboyDetails");
		String deliveryUsername = ExcelUtility.readStringData(0, 4, "deliveryboyDetails");
		String deliveryPassword = ExcelUtility.readStringData(0, 5, "deliveryboyDetails");
		
		
		delivery.clickNewDeliveryboy().enterDeliveryboyName(deliveryName).enterDeliveryboyEmail(deliveryEmail).enterDeliveryboyPhonenumber(deliveryPhonenumber).enterDeliveryboyAddress(deliveryAddress).enterDeliveryboyUsername(deliveryUsername).enterDeliveryboyPassword(deliveryPassword).saveButton();
		
		boolean alertStatus =delivery.alertBoxDisplayed();
		
		Assert.assertTrue(alertStatus, Constant.ERROR_MESSAGE_FOR_DELIVERY_PAGE);
		
		
		

}
	
	@Test(description=" Admin is searching the deliveryboy details")
	public void searchUser() throws IOException {

		LoginPage loginPage = new LoginPage(driver);

		String loginUsername = ExcelUtility.readStringData(0, 0, "loginData");
		String loginPassword = ExcelUtility.readStringData(0, 1, "loginData");

		loginPage.enterUsername(loginUsername).enterPassword(loginPassword);
		
		
		home = loginPage.enterSubmit();
		delivery= home.clickmanageDeliveryMoreInfo();
		
		String deliveryName = ExcelUtility.readStringData(0, 0, "deliveryboyDetails");
		String deliveryEmail = ExcelUtility.readStringData(0, 1, "deliveryboyDetails");
		String deliveryPhonenumber = ExcelUtility.readIntegerData(0, 2, "deliveryboyDetails");
		
		delivery.clickDeliveryboySearch().enterSearchDeliveryBoyName(deliveryName).enterSearchDeliveryBoyEmail(deliveryEmail).enterSearchDeliveryBoyPhoneNumber(deliveryPhonenumber).enterSearchButton();
		
		String searchResult = delivery.getSearchResult();
		Assert.assertEquals(searchResult, deliveryName, Constant.ERROR_MESSAGE_FOR_DELIVERY_SEARCH);
		
	}
	
}