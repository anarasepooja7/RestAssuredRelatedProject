package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageObjectModel {
	public static void main(String args[]) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.instagram.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		
		driver.findElement(By.name("username")).sendKeys("Pooja");
		
		WebElement ele=driver.findElement(By.name("password"));
		driver.navigate().refresh();
		
		ele.sendKeys("Pooja@123");
		
		}

}
