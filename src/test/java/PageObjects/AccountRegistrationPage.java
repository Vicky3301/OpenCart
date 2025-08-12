package PageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;





public class AccountRegistrationPage extends BasePage{
	
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//*[@id=\"input-firstname\"]") 
	WebElement txtFirstName;
	
	@FindBy(xpath="//*[@id=\"input-lastname\"]") 
	WebElement txtLastName;
	
	@FindBy(xpath="//*[@id=\"input-email\"]") 
	WebElement txtEmail;
	
	@FindBy(xpath="//*[@id=\"input-telephone\"]") 
	WebElement txtTelephone;
	
	@FindBy(xpath="//*[@id=\"input-password\"]") 
	WebElement txtPassword;
	
	@FindBy(xpath="//*[@id=\"input-confirm\"]") 
	WebElement txtPasswordConfirm;
	
	@FindBy(xpath="//*[@id=\"content\"]/form/div/div/input[1]") 
	WebElement privacyPolicyBtn;
	
	@FindBy(xpath="//*[@id=\"content\"]/form/div/div/input[2]") 
	WebElement continueBtn;
	
	@FindBy(xpath="//*[@id=\"content\"]/h1") 
	WebElement displayMessage;
	
	public void setFirstName(String name) {
		txtFirstName.sendKeys(name);
	}
	
	public void setLastName(String name) {
			txtLastName.sendKeys(name);
	}
	
	public void setEmail(String name) {
		txtEmail.sendKeys(name);
	}
	
	public void setTelephoneNumber(String name) {
		txtTelephone.sendKeys(name);
	}
	public void setPassword(String name) {
		txtPassword.sendKeys(name);
		txtPasswordConfirm.sendKeys(name);
	}
	
	public void clickPrivacyPolicy() {
		privacyPolicyBtn.click();
	}
	public void ClickContinueBtn() {
		continueBtn.click();
		
		//continueBtn.submit();
		
		//Actions action=new Actions(driver);
		//act.moveToElement()continueBtn.click().perform();
		
		//JavascriptExecutor j= (JavascriptExecutor) driver;
		//js.executeScript("argument[0].click;",continueBtn);
		
		//continueBtn.sendKeys(Keys.RETURN);
		
		//WebDriverWait myWait=new WebDriverWait(driver,Duration.ofSeconds(10));
		//myWait.until(ExpectedConditions.elementToBeClickable(contiueBtn)).click();
		
		
	}
	/*public String displayMessgaeConfirm() {
		try {
			return displayMessage.getText();
		}catch(Exception e) {
			return e.getMessage();
		}
	}*/
	public String displayMessgaeConfirm() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement confirmationMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//h1[text()='Your Account Has Been Created!']")));

			String msg = confirmationMsg.getText();
			System.out.println("✅ Success message found: [" + msg + "]");
			return msg;
		} catch (Exception e) {
			System.out.println("❌ Error fetching confirmation message: " + e.getMessage());
			e.printStackTrace(); // this is very important for debugging
			return "";
		}
	}

}
