package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
    driver.get("https://demo.automationtesting.in/Static.html");
		
		Actions a = new Actions(driver);
		
		WebElement drag = driver.findElement(By.id("angular"));
		
		WebElement drop = driver.findElement(By.id("droparea"));
		
		a.dragAndDrop(drag, drop).perform();
 
		
		

	}

}
