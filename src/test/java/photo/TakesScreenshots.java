package photo;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakesScreenshots {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		
		//access the method photo is taken and stored in RAM
		 File src=ts.getScreenshotAs(OutputType.FILE);
		 
		 //specify the required location
		 File dest=new File("./photo/google.png");
		 
		 
		 FileUtils.copyFile(src, dest);
		 driver.close();

	}

}
