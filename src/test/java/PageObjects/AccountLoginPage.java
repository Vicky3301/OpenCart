package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class AccountLoginPage extends BasePage{
	public AccountLoginPage(WebDriver driver){
		super(driver);
	}

	@FindBy(xpath="//*[@id=\"input-email\"]")WebElement EmailField;
	@FindBy(xpath="//*[@id=\"input-password\"]")WebElement PasswordField;
	@FindBy(xpath="//*[@id=\"content\"]/div/div[2]/div/form/input")WebElement LoginBtn;
	
	
	public void setEmail(String abc) {
		EmailField.sendKeys(abc);
	}
	public void setPassword(String abc) {
		PasswordField.sendKeys(abc);
	}
	public void LoginClick() {
		LoginBtn.click();
	}
}
