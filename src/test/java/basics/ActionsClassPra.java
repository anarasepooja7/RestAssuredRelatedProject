package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClassPra {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/#google_vignette");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//	WebElement ele=driver.findElement(By.id("double-click-btn"));
		
		Actions a=new Actions(driver);
		
//	a.moveToElement(ele).perform();
		
//		a.contextClick(ele).perform();
//		a.doubleClick(ele).perform();
		
		WebElement drag=driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
		WebElement drop=driver.findElement(By.id("trash"));
		
		a.dragAndDrop(drag, drop).perform();
		
		
		
		
		

	}

}
