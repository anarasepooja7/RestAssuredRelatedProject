package photo;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildPopup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		   WebDriver driver=new ChromeDriver();
		   driver.manage().window().maximize();
		   
		   driver.get("https://www.redbus.com/");
		   
		   driver.switchTo().newWindow(WindowType.TAB);
		   driver.get("https://www.amazon.in/");
		   
		   driver.switchTo().newWindow(WindowType.TAB);
		   driver.get("https://www.flipkart.com/");
		   
		   String parent=driver.getWindowHandle();
			System.out.println(parent);
			
			Set<String> childs=driver.getWindowHandles();
			
			for(String child:childs) {
				System.out.println(child);
				
			}
//			driver.quit();
			driver.close();
	}

}
