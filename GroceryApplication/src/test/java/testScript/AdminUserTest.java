package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import mainProject.Base;
import pages.AdminUserPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;

public class AdminUserTest extends Base {
	
	HomePage home;
	AdminUserPage adminPage;
	
@Test(description="Admin is able to add new admin user")
	
	public void addNewUser() throws IOException {
	
        
		LoginPage loginPage = new LoginPage(driver);
		
		RandomDataUtility rd= new RandomDataUtility();

		String loginUsername = ExcelUtility.readStringData(0, 0, "loginData");
		String loginPassword = ExcelUtility.readStringData(0, 1, "loginData");

		loginPage.enterUsername(loginUsername).enterPassword(loginPassword);
		home=loginPage.enterSubmit();
		adminPage= home.clickMoreInfo();
		
		
        String adminUsername=rd.generateRandomUsername();
        String adminPassword=rd.generateRandomPassword();
        
        
        adminPage.clickNewUser().enterUsername(adminUsername).enterPassword(adminPassword).enterUserType().enterSave();
        
        Boolean displayedStaus = adminPage.alertBoxDisplayed();
        Assert.assertTrue(displayedStaus,Constant.ERROR_MESSAGE_FOR_USER);
        
        

    }
	
	@Test(description="Admin is able to search the admin user")
	public void searchUser() throws IOException {

		LoginPage loginPage = new LoginPage(driver);

		String loginUsername = ExcelUtility.readStringData(0, 0, "loginData");
		String loginPassword = ExcelUtility.readStringData(0, 1, "loginData");

		loginPage.enterUsername(loginUsername).enterPassword(loginPassword);
		home=loginPage.enterSubmit();
		adminPage= home.clickMoreInfo();
		
		String searchUsername=ExcelUtility.readStringData(0, 0, "UserData");
		
        
        adminPage.clickSearch().enterSearchUsername(searchUsername).enterSearchType().enterSearchButton();       
        
        String actualSearchResult = adminPage.getSearchResult();
        
        Assert.assertEquals(actualSearchResult,searchUsername,Constant.ERROR_MESSAGE_FOR_USER_SEARCH);
        

    }

}
