package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Test1 {
	
	public WebDriver driver;
@BeforeMethod
public void openApp() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.flipkart.com/");
	Reporter.log(driver.getTitle(),true);
	Reporter.log(driver.getCurrentUrl(),true);
	
}

   @Test
   public void login() throws InterruptedException {
	 WebElement ele=  driver.findElement(By.xpath("//span[text()='Login']"));
	   Actions a=new Actions(driver);
	   Thread.sleep(3000);
	   a.moveToElement(ele).perform();
	   Thread.sleep(3000);
	   driver.findElement(By.xpath("//span[text()='Sign Up']")).click();
   }
   @AfterMethod
   public void closeApp() {
	   driver.close();
   }

}
