package basics;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpeningNewTab {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		
		String parent=driver.getWindowHandle();
		System.out.println(parent);
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://www.flipkart.com/");
		
		Set<String> child=driver.getWindowHandles();
		System.out.println(child);
		for(String ch:child) {
			System.out.print(ch+"");
		}
		
		//switch from child to parent
		driver.switchTo().window(parent);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop");

	}

}
