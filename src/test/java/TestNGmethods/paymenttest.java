package TestNGmethods;

import org.testng.annotations.Test;

public class paymenttest {

	@Test(priority=1,groups= {"sanity","regression","functional"})
	void paymentbyUPI()
	{
		System.out.println("payment by UPI");
	}
	
	@Test(priority=2,groups= {"sanity","regression","functional"})
	void paymentbynetbanking()
	{
		System.out.println("payment by netbanking");
	}
}
