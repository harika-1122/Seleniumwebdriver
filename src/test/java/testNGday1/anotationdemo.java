package testNGday1;
import org.testng.annotations.*;
public class anotationdemo {

	@BeforeSuite
	
	void bs() {
		
		System.out.println("This is before suite");
	}
	
	@AfterSuite
	
	void as() {
		
		System.out.println("This is after suite");
	}
	
	@BeforeTest
	
	void bt() {
		System.out.println("This is before Test");
	}
	
	@AfterTest
	
		void at() {
			System.out.println("This is After Test");
		}
	@Test
	void t() {
		System.out.println("This is Test");
	}
	
	
	@BeforeMethod
	
	void bm() {
		System.out.println("This is before method");
	}
	
	@AfterMethod
	
	void am() {
		System.out.println("This is after method");
	}
	@BeforeClass
	
	void bc()
	{
		System.out.println("This is before class");
	}
	
	@AfterClass
	void ac()
	{
		System.out.println("This is after class");
	}
}
