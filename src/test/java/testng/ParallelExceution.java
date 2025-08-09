package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import org.testng.Reporter;
import org.testng.annotations.Parameters;

public class ParallelExceution {
public WebDriver driver;
@Parameters({"browser"})
@Test
public void login(String browser) {
	if(browser.equals("chrome")) {
		driver=new ChromeDriver(); 
	}
	else if(browser.equals("edge")) {
		driver=new EdgeDriver();
	}
	else if(browser.equals("firefox")) {
		driver=new FirefoxDriver();
		
	}
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.id("email")).sendKeys("admin");
	driver.findElement(By.name("pass")).sendKeys("manager");
	driver.findElement(By.name("login")).click();
	
	Reporter.log(driver.getTitle(),true);
}
}
