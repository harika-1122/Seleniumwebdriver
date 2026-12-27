package Webdrivermethods;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertshandling {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//normal java scritpt alerts
		
		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Thread.sleep(5000);
		Alert a =driver.switchTo().alert(); //storing the alert window using variable type Alert
		System.out.println(a.getText());
		a.accept();
		*/
		
		//confirmation alerts
		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(5000);
		Alert a =driver.switchTo().alert();
		a.accept();			//for OK button
		a.dismiss();		//close alert using cancel button
		*/
		
		//prompting alerts
		 driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		 Thread.sleep(5000);
		 Alert a =driver.switchTo().alert();
		 a.sendKeys("hello");
		 a.accept();			//for OK button
			
	}
	}
