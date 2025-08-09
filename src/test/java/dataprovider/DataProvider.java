package dataprovider;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataProvider {
public static void main(String args[]) throws FileNotFoundException ,IOException {
	Properties p=new Properties();
	p.load(new FileInputStream("./data2.properties"));
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get(p.getProperty("url"));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.findElement(By.name("username")).sendKeys(p.getProperty("username"));
	driver.findElement(By.name("password")).sendKeys(p.getProperty("password"));
	driver.findElement(By.xpath("//div[text()='Log in']")).click();
	
	driver.close();
}
}