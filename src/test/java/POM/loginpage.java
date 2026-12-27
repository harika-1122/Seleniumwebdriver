package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpage {

	WebDriver driver;
	//constructor initiate the driver
	loginpage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	//locators
	

	By txt_user_loc=By.xpath("//input[@placeholder='Username']");
	By txt_pwd_loc=By.xpath("//input[@placeholder='Password']");
	By btn_login_loc=By.xpath("//button[normalize-space()='Login']");
	//action methods
	
	public void setusername(String user) {
		driver.findElement(txt_user_loc).sendKeys(user);
	}
	
	public void setpassword(String pwd) {
		driver.findElement(txt_pwd_loc).sendKeys(pwd);
	}
	public void clickLogin() {
		driver.findElement(btn_login_loc).click();
	}

	
}
