package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.ebay.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//	WebElement ele=driver.findElement(By.xpath("//a[text()='Electronics']"));
	
		
WebElement ele1=driver.findElement(By.xpath("//a[text()='Sports']"));
		
		
Actions a=new Actions(driver);
	
//	a.moveToElement(ele).perform();
	
a.moveToElement(ele1).perform();
//	
	Thread.sleep(3000);
	
//	driver.findElement(By.xpath("//a[text()='Samsung']")).click();
	
driver.findElement(By.xpath("//a[text()='Swimming']")).click();
	
		
		

	}

}
