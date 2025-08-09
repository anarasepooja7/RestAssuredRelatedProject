package xmlParsing;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.io.SAXReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XMLParsingInstagram1 {

	public static void main(String[] args) throws FileNotFoundException, DocumentException {
		
		FileInputStream fis=new FileInputStream("./instagram.xml");
	
		SAXReader saxReader=new SAXReader();
		
		Document document=saxReader.read(fis);
		
		String mobNo=document.selectSingleNode("//signup/mobNo").getText();
		String password=document.selectSingleNode("//signup/password").getText();
		String fullname=document.selectSingleNode("//signup/fullname").getText();
		String username=document.selectSingleNode("//signup/username").getText();
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		 driver.findElement(By.xpath("//span[text()='Sign up']")).click();
		driver.findElement(By.xpath("//input[@aria-label='Mobile Number or Email']")).sendKeys(mobNo);
		driver.findElement(By.xpath("//input[@aria-label='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@aria-label='Full Name']")).sendKeys(fullname);
		driver.findElement(By.xpath("//input[@aria-label='Username']")).sendKeys(username);
		driver.findElement(By.xpath("//button[text()='Sign up']")).click();
		
		
		

	}

}
