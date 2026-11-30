package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainProject.Base;
import pages.HomePage;
import pages.ManagePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class ManagePagesTest extends Base {
	HomePage home;
	ManagePage lp;
	@Test
	public void addNewManagePage() throws IOException {
		

		LoginPage loginPage = new LoginPage(driver);
		
		String loginUsername= ExcelUtility.readStringData(0, 0, "loginData");
		String loginPassword = ExcelUtility.readStringData(0, 1, "loginData");
		
		loginPage.enterUsername(loginUsername).enterPassword(loginPassword);
		
		
		home = loginPage.enterSubmit();
		
		
		lp = home.clickmanagPageMoreInfo();
		
		String title = ExcelUtility.readStringData(0, 0, "managePage");
		String description = ExcelUtility.readStringData(0, 1, "managePage");
		String page = ExcelUtility.readStringData(0, 2, "managePage");
		String image= "C:\\Users\\HP\\eclipse-workspace\\GroceryApplication\\src\\test\\resources\\image1.jpg";
		
		lp.clickAddNewPage().enterTitle(title).enterDescription(description).enterImage(image).enterPage(page).scrollToSave();
		String actualbrowsertitle = lp.getURL();
		String expectedtitle="https://groceryapp.uniqassosiates.com/admin/page/add";
		Assert.assertEquals(actualbrowsertitle,expectedtitle, Constant.ERROR_MESSAGE_FOR_MANAGE_PAGE);
		
		
		
	}
	
	@Test
	public void searchManagePage() throws IOException {
			
	
			LoginPage loginPage = new LoginPage(driver);
			
			String loginUsername= ExcelUtility.readStringData(0, 0, "loginData");
			String loginPassword = ExcelUtility.readStringData(0, 1, "loginData");
			
			loginPage.enterUsername(loginUsername).enterPassword(loginPassword);
			
			home = loginPage.enterSubmit();
			
			
			String title = ExcelUtility.readStringData(0, 0, "managePage");
			
			lp = home.clickmanagPageMoreInfo();
			lp.clickSearch().enterSearchTitle(title).clickSearchButton();
		    
			String actualdetails= lp.getDetails();
			
			Assert.assertEquals(actualdetails, title,Constant.ERROR_MESSAGE_FOR_MANAGE_PAGE_SEARCH);
			
	
	}
}
