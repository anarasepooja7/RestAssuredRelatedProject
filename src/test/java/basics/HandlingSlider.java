package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingSlider {

 public static void main(String Args[]) throws InterruptedException {
	 WebDriver driver=new ChromeDriver();
	 driver.get("https://www.tutorialspoint.com/selenium/practice/slider.php");
	 driver.manage().window().maximize();
	 
	 Thread.sleep(3000);
	 Actions a=new Actions(driver);
	 WebElement slider=driver.findElement(By.id("ageInputId"));
	 a.dragAndDropBy(slider, 90, 0).build().perform();
 }
	
}
