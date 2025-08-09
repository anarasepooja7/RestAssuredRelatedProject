package basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		
		WebElement ele=driver.findElement(By.id("searchDropdownBox"));
		
		Select select=new Select(ele);
		
		select.selectByIndex(5);
		Thread.sleep(2000);	
		select.selectByValue("search-alias=baby");
		Thread.sleep(2000);	
		select.selectByVisibleText("Computers & Accessories");
		Thread.sleep(2000);	
		List<WebElement> options=select.getOptions();
		
		System.out.println(options.size());
		
		for(WebElement opt:options) {
			System.out.println(opt.getText());
		}
		
		
		driver.close();
	}

}
