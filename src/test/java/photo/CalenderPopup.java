package photo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderPopup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
   WebDriver driver=new ChromeDriver();
   driver.manage().window().maximize();
   
   driver.get("https://www.redbus.com/");
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   Thread.sleep(3000);
   driver.findElement(By.id("onward_cal")).click();
   
   driver.findElement(By.xpath("//span[text()='5']")).click();
   driver.close();
	}

}
