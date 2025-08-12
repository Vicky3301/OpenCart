package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountLoginPage;
import PageObjects.HomePage;
import PageObjects.MyAccountPage;
import TestBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDataDrivernTest extends BaseClass {
	
	@Test(dataProvider="Login",dataProviderClass=DataProviders.class,groups={"dataDriver","master"})
	public void LoginDDT(String username ,String password,String status) {
		
		try {

			System.out.println("-------------------------------Stsrting TestCase 3 ------------------------------");
			logger.info("Starting TC003_LoginDataDrivenTest");
			HomePage hp=new HomePage(driver);
			AccountLoginPage alp=new AccountLoginPage(driver);
			MyAccountPage map=new MyAccountPage(driver);
			hp.clickMyAccount();
			hp.clickLoginBtn();
			
			alp.setEmail(username);
			alp.setPassword(password);
			alp.LoginClick();
			boolean actualStatus = map.isMyAccountDisplayed();
			
			if (status.equalsIgnoreCase("valid")) {
			    // Expect login to succeed
			    if (actualStatus) {
			        map.ClickLogout();
			    }
			    Assert.assertTrue(actualStatus, "Expected login to succeed for valid status");
			}

			else if (status.equalsIgnoreCase("invalid")) {
			    // Expect login to fail
			    if (actualStatus) {	 
			        map.ClickLogout();
			    }
			    Assert.assertFalse(actualStatus, "Expected login to fail for invalid status");
			}

			else {
			    Assert.fail("Unexpected status value: " + status);
			}
		}catch (Exception e) {
		    e.printStackTrace();
		    Assert.fail("Test failed with exception: " + e.getMessage());
		}
		logger.info("TC003_LoginDataDrivenTest Ended");

		System.out.println("-------------------------------Ending TestCase 3 ------------------------------");
	}
}
