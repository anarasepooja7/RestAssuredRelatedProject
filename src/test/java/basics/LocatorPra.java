package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorPra {

	public static void main(String args[]) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
//	driver.findElement(By.cssSelector("input.inputtext _55r1 _6luy _9npi")).sendKeys("abc");
	
	//tagname[AN="AV"] input[id="email"] 
	//tagname.className  input.
	
	//tagname#idname   input#email
	
	// input[id^="em"]
	//^=starts with
	//$=ends with input[name$="mil"]
	//*=contains
	
	
//	driver.close();
	
	driver.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy']")).sendKeys("jfjdhfj");
	
	//-> //tagname[@AN="AV"]
	//=> //tagname[text()="text value"]
	driver.findElement(By.xpath("//a[text()='Create new account']")).click();
	
	//-> //tagname(contains(@AN,''))
	//->//tagname(contains(text(),'')
	
	
	
	
	
	}

	
	
}
