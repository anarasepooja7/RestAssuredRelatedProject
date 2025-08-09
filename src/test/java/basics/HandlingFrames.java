package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingFrames {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://paytm.com/");
		
		driver.findElement(By.xpath("//span[text()='Sign In']")).click();
		
//		Actions a=new Actions(driver);
//		a.moveToElement(ele).perform();
		Thread.sleep(3000);
//	  driver.findElement(By.xpath("//a[text()='Your Account']")).click();
//	  Thread.sleep(3000);
	 // driver.switchTo().frame(0);
//	  driver.findElement(By.xpath("privacy policy")).click();
	  
	  driver.findElement(By.xpath("//img[@alt='close']")).click();
//	  driver.findElement(By.id("userName")).sendKeys("8374476746");
	  Thread.sleep(3000);
	  driver.switchTo().defaultContent();
	  driver.findElement(By.xpath("//span[text()='Flights']")).click();
	  Thread.sleep(3000);
	  driver.close();
	  
	  

	}

}
