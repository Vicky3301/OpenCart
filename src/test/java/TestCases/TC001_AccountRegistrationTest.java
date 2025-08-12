package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountRegistrationPage;
import PageObjects.HomePage;
import TestBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	  @Test(groups={"Regression","master"})
	  public void verify_account_registrationTest() {
		System.out.println("-------------------------------Starting TestCase 1 ------------------------------");
		logger.info("-------------------------------Starting TestCase 1 ------------------------------");
		try {
	    HomePage hp=new HomePage(driver);
	    AccountRegistrationPage arp =new AccountRegistrationPage(driver);
	    
	    hp.clickMyAccount();
	    hp.clickRegisterBtn();
	    
	    arp.setFirstName(randomString());
	    arp.setLastName(randomString());
	    arp.setEmail(randomString()+"@gmail.com");
	    arp.setPassword(randomAlphaNumeric());
	    arp.setTelephoneNumber(randomNumeric());
	    arp.clickPrivacyPolicy();
	    arp.ClickContinueBtn();
	    String message = arp.displayMessgaeConfirm();
	    System.out.println("Actual success message: " + message);
	    logger.info("Success message: " + message);
	    Assert.assertEquals(message.trim(), "Your Account Has Been Created!");
		}catch(Exception  e) {
			Assert.fail();
		}

		logger.info("-------------------------------Ending TestCase 1 ------------------------------");
		System.out.println("-------------------------------Ending TestCase 1 ------------------------------");
  }
}
