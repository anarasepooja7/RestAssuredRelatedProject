package orangeHRM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyInfoPage {

	@FindBy(name="firstName")
	private WebElement firstName;
	
	
	@FindBy(name="middleName")
	private WebElement middleName;
	
	@FindBy(name="lastName")
	private WebElement lastname;
	
	public MyInfoPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void first(String fname) {
		firstName.sendKeys(fname);	
	}
	
	public void middle(String mname) {
		firstName.sendKeys(mname);	
	}
	
	public void last(String lname) {
		firstName.sendKeys(lname);	
	}
}
