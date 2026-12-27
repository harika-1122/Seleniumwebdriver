package testNGday1;
import org.testng.Assert;
import org.testng.annotations.Test;

public class assertionsdemo {
	
	@Test

	void testtitle() {
		
		String exp_title="Opencart";
		
		String act_title="Openshop";
		//Assert.assertEquals(exp_title, act_title);
		if(exp_title.equals(act_title)) {
			System.out.println("passed");
			Assert.assertTrue(true);
		}
		else {
			System.out.println("failed");
			Assert.assertTrue(false);
	}	
		}
}
