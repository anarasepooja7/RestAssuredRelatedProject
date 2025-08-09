package orangeHRM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIMPage {

	@FindBy(xpath="//span[text()='PIM']")
	private WebElement PIMclick;
	
	
	@FindBy(xpath="//input[@placeholder='Type for hints...']")
	private WebElement empName;
	
	@FindBy(xpath="//div[text()='-- Select --'][1]")
	private WebElement selectEle;
	
	public PIMPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void click() {
		PIMclick.click();
	}
	
	public void empName(String ename) {
		empName.sendKeys(ename);
	}
	public void select() {
		selectEle.click();
	}
}
