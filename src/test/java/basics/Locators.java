package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.facebook.com/");
		
//		driver.findElement(By.linkText("Forgotten password?")).click();
//		Thread.sleep(2000);
//	driver.findElement(By.partialLinkText("Forgotten")).click();
		
//		driver.findElement(By.cssSelector("a[href*='recover']")).click();
		
//		driver.findElement(By.xpath("//a[text()='Forgotten password?']")).click();
//		
//driver.findElement(By.xpath("//a[contains(@href,'recover')]")).click();
		
		driver.get("https://www.fecebook.com/");
//		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("Pooja Anarase");
		driver.findElement(By.xpath("//input[@type='hidden'][2]")).sendKeys("Pooja");
		//driver.findElement(By.xpath("//div[text()='Google offered in:  ']"));
		//driver.findElement(By.xpath("//div[text()='Google offered in:  ']"));
		
	}

}
