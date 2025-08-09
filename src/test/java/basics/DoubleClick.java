package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://qa-practice.netlify.app/double-click");
		
		WebElement ele=driver.findElement(By.id("double-click-btn"));
		
      Actions action=new Actions(driver);
		
		Thread.sleep(2000);
		
		action.doubleClick(ele).perform();
		
		

	}

}
