package Webdrivermethods;

import java.util.List;

import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class HandlingCheckboxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1)select specific checkbox
		
		//driver.findElement(By.xpath("//input[@id='monday']")).click();
		
		//2)select all the check boxes
		
		List <WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		/*for(WebElement checkbox:checkboxes) {
			checkbox.click();
		
		}*/
		
		//3)select last three check boxes  (total check boxes-how many check boxes you want to select from last(7-3=4)=starting index)
		
		/*for(int i=4;i<checkboxes.size();i++)
		{
		checkboxes.get(i).click();	
		}*/
		
		//4)select first three check boxes
		for(int i=0;i<3;i++) {
			checkboxes.get(i).click();
		}
		
		
		//5)remove the selected checkboxes and select remaining checkboxes
		for(int i=0;i<checkboxes.size();i++) {
			checkboxes.get(i).click();
		
		}
		
		//*********6)remove the already selected check boxes
		
	Thread.sleep(5000);
		
		/*for(int i=0;i<checkboxes.size();i++) {
			
			if(checkboxes.get(i).isSelected())
			checkboxes.get(i).click();
		}*/
		
		
	
	
	}
}
	

