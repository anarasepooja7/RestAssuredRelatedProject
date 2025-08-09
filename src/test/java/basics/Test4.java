package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test4 {
 public static void main(String args[]) throws InterruptedException {
	 WebDriver driver=new ChromeDriver();
	 
	 driver.get("https://www.facebook.com/");
 driver.manage().window().maximize();
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
	driver.findElement(By.name("email")).sendKeys("anarasepooja7@gmail.com");
	driver.findElement(By.id("pass")).sendKeys("Pooja@123");
	Thread.sleep(3000);
	driver.findElement(By.name("login")).click();
	Thread.sleep(3000);
	driver.close();
	 
	 
 }
}
