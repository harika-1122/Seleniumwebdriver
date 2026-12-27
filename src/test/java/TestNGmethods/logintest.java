package TestNGmethods;

import org.testng.annotations.Test;

public class logintest {

	@Test(priority=1,groups= {"sanity"})
void loginbyEmail()
{
		System.out.println("loginby email");
	}
	@Test(priority=1,groups= {"sanity"})
	void loginbyfacebook()
	{
			System.out.println("loginby email");
		}
}
