package photo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrollbar {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		 js.executeScript("window.scrollBy(0,5000)");
//		 
//		 Thread.sleep(3000);
//		 
//		 js.executeScript("window.scrollBy(0,-5000)");
//		 Thread.sleep(3000);
//		 
// js.executeScript("window.scrollBy(5000,0)");
//		 
//		 Thread.sleep(3000);
//		 
		
//		 js.executeScript("window.scrollBy(-5000,0)");
//		 Thread.sleep(3000);
//		 
		
		WebElement ele=driver.findElement(By.xpath("//img[contains(@alt,'Medu Vada Maker')]"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
      js.executeScript("arguments[0].scrollIntoView();",ele);
      
      ele.click();

	}

}
