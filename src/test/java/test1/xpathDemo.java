package test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathDemo {
public static void main (String[] args) {
	
	WebDriver driver= new ChromeDriver();
	driver.get("https://demo.nopcommerce.com/");
	
	driver.manage().window().maximize();
	//absolute xpath with single attribute//
	//driver.findElement(By.xpath("/html/body/div[6]/div[1]/div[2]/div[2]/form/input"));
	
	
	//relative xpath`1
	
	//tagnamebb
	//driver.findElement(By.xpath("//img[@title='Show details for Apple MacBook Pro']")).click();
	//driver.findElement(By.xpath("//input[@placeholder='Search store'][@name='q']")).sendKeys("mouse");
	
	
	//And Or operators
	
	//driver.findElement(By.xpath("//input[@placeholder='Search store' or @name='q']")).sendKeys("mouse");

	//xpath with Inner text--- text()
	
	//driver.findElement(By.xpath("//a[text()='Apple MacBook Pro']")).click();
	
	
//----to locate dynamic elements with  below methods	
	
	//xpath with contains() method
	
	//driver.findElement(By.xpath("//input[con tains(@placeholder,'Searc')]")).sendKeys("connectors");
	
	//xpath with starts-with()
	
	//driver.findElement(By.xpath("//input[starts-with(@placeholder,'Searc')]")).sendKeys("connectors");
	
	
	//chained Xpath
	
	driver.findElement(By.xpath("//div[@id='logo']/a/img")).isDisplayed();
	
	//xpath axis
	
	driver.quit();
	
}





}
