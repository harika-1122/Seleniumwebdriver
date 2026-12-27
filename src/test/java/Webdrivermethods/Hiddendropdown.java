package Webdrivermethods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Hiddendropdown {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();	
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	WebDriverWait mywait= new WebDriverWait(driver,Duration.ofSeconds(10));
	
	//login
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	 WebElement loginbtn=mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
	 loginbtn.click();
	 
	 //click PIM
	 
	 driver.findElement(By.xpath("//span[normalize-space()='PIM'])[1]")).click();
	//click on drop down 
	 driver.findElement(By.xpath("//div[6]//div[1]//div[2]//div[1]//div[1]//div[2]//i[1]")).click();
	 Thread.sleep(5000);
	 //single option
	 
	 /*1)turn on debugger
	  * 2)select the dropdown and wait for 5 seconds 
	  * 3)select elements and inspect the particular drop down
	  * 
	  */
	 
	 //in dev tools evet listener->inspect dropdown and remove blur option and now we can directly inspect the options in the list
	 

	 driver.findElement(By.xpath("//span[normalize-space()='Financial Analyst']")).click();
	 //count number of options
	 
	 List<WebElement> options =driver.findElements(By.xpath("//div[@role='listbox']//span"));
	 System.out.println("number of options:" +options.size());
	 
	 
	 //printing
	 
	 for(WebEment op:options)
	 {
		 System.out.println(op.gettext());
	 }
	}
}
