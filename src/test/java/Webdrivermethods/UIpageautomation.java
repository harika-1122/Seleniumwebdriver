package Webdrivermethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UIpageautomation {
public static void main(String args[]) throws InterruptedException
{
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.dummyticket.com/dummy-ticket-for-visa-application/");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("//p[@id='departon_field']//span[@class='woocommerce-input-wrapper']")).click();
	
	String requiredday="22";
	String requiredmonth="Jun";
	String requiredyear="2027";
	
	
	WebElement year= driver.findElement(By.xpath("//select[@aria-label='Select year']"));
	Select yr=new Select(year);
	yr.selectByValue(requiredyear);
	
		WebElement month= driver.findElement(By.xpath("//div//select[@class='ui-datepicker-month']"));
		Select mn=new Select(month);
		mn.selectByVisibleText(requiredmonth);
		
		//System.out.println("required month and year selected:" +mn +yr);
		Thread.sleep(3000);
	
	List <WebElement> date=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
	for(WebElement dt:date)	{
		if(dt.getText().equals(requiredday)) {
			dt.click();
			break;
		}
		
		
		
	}
	
}
}