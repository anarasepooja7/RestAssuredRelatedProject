package xmlParsing;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.io.SAXReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XMLParsingInstagram {

	public static void main(String[] args) throws FileNotFoundException, DocumentException {
		// TODO Auto-generated method stub
    FileInputStream fileinputStream=new FileInputStream("./data.xml");
    
    SAXReader saxReader=new SAXReader();
    
   Document document=saxReader.read(fileinputStream);
   String url=document.selectSingleNode("//menu/instagram").getText();
   String username=document.selectSingleNode("//menu/username").getText();
   String password=document.selectSingleNode("//menu/password").getText();
   
   WebDriver driver=new ChromeDriver();
   driver.get(url);
   driver.manage().window().maximize();
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   
   driver.findElement(By.name("username")).sendKeys(username);
   driver.findElement(By.name("password")).sendKeys(password);
   
   driver.findElement(By.xpath("//span[text()='Sign up']")).click();
   
	}

}
