package dataprovider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {
	@DataProvider
	public Object[][] getData(){
		Object[][] a=new Object[3][2];
		
		a[0][0]="Pooja";
		a[0][1]="Pooja@123";
		
		a[1][0]="1223445";
		a[1][1]="84848";
		
		a[2][0]="#%#^@^&";
		a[2][1]="%#&@^&(!(";
		
		return a;
		
		
	}
	
	@Test (dataProvider="getData")
	public void userDetails(String username,String password) {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).sendKeys(password);
		
	}
	
}
