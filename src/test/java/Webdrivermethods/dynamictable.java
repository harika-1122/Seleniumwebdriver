package Webdrivermethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamictable {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		
		
		//repeating pages
		
		for(int p=1;p<=4;p++)
		{
			if(p>1)
			{
				WebElement activepage= driver.findElement(By.xpath("//ul[@class='pagination']//*[text()="+p+"]"));
				activepage.click();	
			
			}
			//reading no.of rows
			
			int noofRows=driver.findElements(By.xpath("//div[@class='table-container']//table//tbody//tr")).size();
			for(int r=1;r<=noofRows;r++) {
		String Name= driver.findElement(By.xpath("//div[@class='table-container']//table//tbody//tr["+r+"]//td[2]")).getText();
		System.out.println("names of the page are:"+Name );
		String price= driver.findElement(By.xpath("//div[@class='table-container']//table//tbody//tr["+r+"]//td[3]")).getText();
		System.out.println("price of the page are:"+price );
		List <WebElement> checkboxes=driver.findElements(By.xpath("//div[@class='table-container']//table//tbody//tr["+r+"]//input[@type='checkbox']"));
		for(WebElement checkbox:checkboxes) {
			checkbox.click();
			}
		
		}

		}
	}
}
