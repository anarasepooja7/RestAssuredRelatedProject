package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Test2 {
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
public void search() throws InterruptedException {
	Thread.sleep(3000);
	driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).sendKeys("Laptop under 20000");
	Thread.sleep(3000);
}

@AfterMethod
public void closeApp() {
	driver.close();
}
}
