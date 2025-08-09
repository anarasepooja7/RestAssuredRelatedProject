package pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Instagram {
	

	
@FindBy(name="username")
private WebElement emailTextBox;

@FindBy(name="password")
private WebElement passwordTextBox;

@FindBy(xpath="//button[@type='submit']")
private WebElement loginButton;

public Instagram(WebDriver driver) {
	PageFactory.initElements(driver, this);
	
}

public void emailAddress(String email) {
	emailTextBox.sendKeys(email);
}

public void password(String password) {
	passwordTextBox.sendKeys(password);
}

public void login() {
	loginButton.click();
}
}
