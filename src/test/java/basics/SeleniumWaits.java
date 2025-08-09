package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumWaits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https:www.facebook.com");
		
		//implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("email")).sendKeys("pooja7gmail.com");
		driver.findElement(By.id("pass")).sendKeys("Pooja");
		
		
		//fluent wait
//		 Wait<WebDriver>wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(20)).
//				 pollingEvery(Duration.ofSeconds(5)).ignoring(Exception.class);
//		 WebElement ele=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("login")));
//			ele.click();
		 
		//Explicit wait
//		WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(10));
//		WebElement ele1=wait1.until(ExpectedConditions.visibilityOfElementLocated(By.name("login")));
//		ele1.click();
//		driver.findElement(By.name("login")).click();
        
		
	}

}
