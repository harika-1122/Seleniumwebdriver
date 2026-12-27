package testNGday1;

import org.testng.annotations.Test;

/*open app
 * login
 * logout
 */
public class sampletestcase {

	@Test(priority=1)
	void openapp()
	{
		System.out.println("opening app");
	}
	 @Test(priority=2)
	 
	 void login()
	 {
		 System.out.println("login done");
	 }
	
	 @Test(priority=3)
	 
	 void logoutapp()
	 {
		 System.out.println("logout done");
	 }
}
