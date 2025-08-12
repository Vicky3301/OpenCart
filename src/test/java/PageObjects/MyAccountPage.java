package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
	
	
	
	public MyAccountPage(WebDriver driver) {

		super(driver);
	}

	@FindBy(xpath="//*[@id=\"content\"]/h2[1]") WebElement ConfirmationMessage;
	@FindBy(xpath="//*[@id=\"column-right\"]/div/a[13]") WebElement LogoutBtn;
	
	public boolean isMyAccountDisplayed() {
		try {
		return ConfirmationMessage.isDisplayed();
		}catch(Exception e) {
			return false;
		}
	}
	public void ClickLogout() {
		LogoutBtn.click();
	}
}
