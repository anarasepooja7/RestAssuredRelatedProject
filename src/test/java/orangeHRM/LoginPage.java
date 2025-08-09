package orangeHRM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	@FindBy(name="username")
	private WebElement EmailCheckBox;
	
	@FindBy(name="password")
	private WebElement PasswordCheckBox;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement LoginButton;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void EmailAddress(String email) {
		EmailCheckBox.sendKeys(email);	
	}
	
	public void password(String pass) {
		PasswordCheckBox.sendKeys(pass);
	}
	
	public void login() {
		LoginButton.click();
	}
	
}
