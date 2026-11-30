 package testScript;



import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constant.Constant;
import mainProject.Base;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base{
	
	HomePage home;
	
	@Test(priority=1 , description="User is trying to login with valid credentials",groups= {"smoke"})
	public void validCredentials() throws IOException {
		
		LoginPage loginPage = new LoginPage(driver);
		
		String loginUsername= ExcelUtility.readStringData(0, 0, "loginData");
		String loginPassword = ExcelUtility.readStringData(0, 1, "loginData");
		
		loginPage.enterUsername(loginUsername).enterPassword(loginPassword);
		
		home=loginPage.enterSubmit();
		
		boolean dashboardDisplay = loginPage.verifyWhetherDashboardDisplayed();
		Assert.assertTrue(dashboardDisplay, Constant.ERROR_MESSAGE_FOR_VALID_CREDENTIAL);
		
		
	}
	
	@Test(priority=2,description="User is trying to login with invalid credentials",groups= {"smoke"})
	public void invalidCredentials() throws IOException {
			
			LoginPage loginPage = new LoginPage(driver);
			
			String loginUsername= ExcelUtility.readStringData(1, 0, "loginData");
			String loginPassword = ExcelUtility.readStringData(1, 1, "loginData");
			
			loginPage.enterUsername(loginUsername).enterPassword(loginPassword).enterSubmit();
			
			String actualName =  loginPage.getName() ;
			String expectedName = "7rmart supermarket";
			
			Assert.assertEquals(actualName, expectedName, Constant.ERROR_MESSAGE_FOR_INVALID_CREDENTIAL);
			
			
			
	}
	
	@Test(priority=3,description="User is trying to login with invalid username",retryAnalyzer=retry.Retry.class)
	public void invalidusernameCredentials(String loginUsername, String loginPassword) throws IOException {
		
		LoginPage loginPage = new LoginPage(driver);
		
		/*
		 * String loginUsername= ExcelUtility.readStringData(2, 0, "loginData"); String
		 * loginPassword = ExcelUtility.readStringData(2, 1, "loginData");
		 */
		loginPage.enterUsername(loginUsername).enterPassword(loginPassword).enterSubmit();
		
		String actualName =  loginPage.getName() ;
		String expectedName = "7rmart supermarket";
		
		Assert.assertEquals(actualName, expectedName, Constant.ERROR_MESSAGE_FOR_INVALID_USERNAME_CREDENTIAL);
		
		
	}
	
	@Test(priority=4,description="User is trying to login with invalid password",dataProvider = "LoginData")
	
	public void invalidPasswordCredentials() throws IOException {
			
			LoginPage loginPage = new LoginPage(driver);
			
			
			  String loginUsername= ExcelUtility.readStringData(3, 0, "loginData"); String
			  loginPassword = ExcelUtility.readStringData(3, 1, "loginData");
			 
			
			loginPage.enterUsername(loginUsername).enterPassword(loginPassword).enterSubmit();
			
			String actualName =  loginPage.getName() ;
			String expectedName = "7rmart supermarket";
			Assert.assertEquals(actualName, expectedName, Constant.ERROR_MESSAGE_FOR_INVALID_PASSWORD_CREDENTIAL);
			
	}
	
	@DataProvider(name = "LoginData")
	public Object[][] getDataFromDataProvider(){
		
		return new Object[][] { new Object[] {"admin","invalid"},new Object[] {"admin","Test"}};
		
	}
 
}
