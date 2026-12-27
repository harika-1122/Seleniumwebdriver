package testNGday1;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softassertiontest {

	
	@Test
	
		void testsoftassertion() {
			System.out.println("test1");
			System.out.println("test2");
			
			SoftAssert sa= new SoftAssert();
			sa.assertEquals(1, 2);
			
			
			System.out.println("test3");
			System.out.println("test4");
			sa.assertAll();
		}
		
}

