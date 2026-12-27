package testNGday1;

import org.testng.Assert;
import org.testng.annotations.Test;


public class Hardassertions {

	
	@Test
	
	void test()
	{
		
		System.out.println("test1");
		Assert.assertEquals("harika","Harika");  //return true
		Assert.assertNotEquals(123,123);  //return false
		//Assert.asserttrue(true);      //passed
		//Assert.asserttrue(false);  //failed

		//Assert.asserttrue(1=2);               //fail
		//Assert.asserttrue(1=1);               //pass


		//Assert.assertfalse(1=2);               //pass
		//Assert.assertfalse(1=1);               //fail
System.out.println("testn");
	}
}
