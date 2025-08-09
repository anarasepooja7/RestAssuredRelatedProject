package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SkipTestCases {

	@Test(priority=3,invocationCount=3)
	public void run() {
		Reporter.log("Run",true);	}
	
	
	@Test(enabled=false)
	public void eat() {
		Reporter.log("Eat",true);
	}
}
