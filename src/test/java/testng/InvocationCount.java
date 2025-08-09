package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class InvocationCount {

	@Test(priority=3,invocationCount=3)
	public void run() {
		Reporter.log("Run",true);	}
	
	
	@Test(priority=-1)
	public void eat() {
		Reporter.log("Eat",true);
	}
	
	@Test(priority=1)
	public void drink() {
		Reporter.log("Drink",true);
	}
}
