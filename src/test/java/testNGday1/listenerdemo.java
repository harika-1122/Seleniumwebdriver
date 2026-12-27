package testNGday1;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class listenerdemo implements ITestListener
{
	public void onStart(ITestContext context) {
	    System.out.println("Test execution started");
	  }
	
	public void onTestStart(ITestResult result) {
	    System.out.println("Test started");
	  }

	public void onTestSuccess(ITestResult result) {
	   System.out.println("test passed");
	  }

	 
	public void onTestFailure(ITestResult result) {
		 System.out.println("test failed");
	  }

	public void onTestSkipped(ITestResult result) {
		 System.out.println("test skipped");
	  }

	 
	/*public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		 System.out.println("test passed");
	  }

	
	public void onTestFailedWithTimeout(ITestResult result) {
	    onTestFailure(result);
	  }
*/
	 
	  
}
 

