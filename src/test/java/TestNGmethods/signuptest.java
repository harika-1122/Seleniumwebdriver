package TestNGmethods;

import org.testng.annotations.Test;

public class signuptest {
@Test(priority=1,groups= {"regression"})
void signupbyemail()
{
	System.out.println("sign up directly");
}

@Test(priority=1,groups= {"regression"})
void signupbyfacebook()
{
	System.out.println("sign up by facebook");
}


}
