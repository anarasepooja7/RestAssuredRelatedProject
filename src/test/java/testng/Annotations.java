package testng;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations {

	@Test
	public void test() {
		Reporter.log("Test",true);
	}
	
	@BeforeClass
	public void beforeclass() {
		Reporter.log("BeforeClass",true);
	}
	
	@BeforeMethod
	public void beforeMathod() {
		Reporter.log("BeforeMethod",true);
	}
	
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("BeforeSuite",true);
	}
	
	@BeforeTest
	public void beforeTest() {
		Reporter.log("BeforeTest",true);
	}
	
	@AfterClass
	public void afterclass() {
		Reporter.log("AfterClass",true);
	}
	
	@AfterMethod
	public void afterMathod() {
		Reporter.log("AfterMethod",true);
	}
	
	@AfterSuite
	public void afterSuite() {
		Reporter.log("AfterSuite",true);
	}
	
	@AfterTest
	public void afterTest() {
		Reporter.log("AfterTest",true);
	}
}
