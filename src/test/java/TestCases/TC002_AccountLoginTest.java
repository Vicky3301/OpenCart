package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountLoginPage;
import PageObjects.HomePage;
import PageObjects.MyAccountPage;
import TestBase.BaseClass;


public class TC002_AccountLoginTest extends BaseClass{
	
	@Test(groups="sanity")
	public void verify_account_login() {

		System.out.println("-------------------------------Starting TestCase 2 ------------------------------");
		logger.info("-------------------------------Starting TestCase 2 ------------------------------");
		try {
		
		HomePage hp=new HomePage(driver);
		AccountLoginPage alp=new AccountLoginPage(driver);
		MyAccountPage map=new MyAccountPage(driver);
		
		hp.clickMyAccount();
		hp.clickLoginBtn();
		
		alp.setEmail(p.getProperty("email"));
		alp.setPassword(p.getProperty("password"));
		alp.LoginClick();
		
		boolean status = map.isMyAccountDisplayed();
		Assert.assertTrue(status);
		}catch(Exception e) {
			Assert.fail();
		}
		logger.info("-------------------------------Ending TestCase 2 ------------------------------");

		System.out.println("-------------------------------Ending TestCase 2 ------------------------------");
	} 
}
