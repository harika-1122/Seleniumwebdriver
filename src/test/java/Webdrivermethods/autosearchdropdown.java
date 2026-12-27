package Webdrivermethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosearchdropdown {

	public static void main(String args[]) throws InterruptedException
	{
		/*WebDriver driver =new ChromeDriver();
		driver.get("http://www.google.com");
		driver.manage().window().maximize();
		driver.findElement(By.name("q")).sendKeys("selenium");
		Thread.sleep(5000);
		List<WebElement> l= driver.findElements(By.xpath("//ul[@role='listbox']//li//div[role='option']"));
		System.out.println(l.size());
		
		for(int i=0;i<l.size();i++) {
			System.out.println(l.get(i).getText());
		if(l.get(i).equals("selenium")) {
			l.get(i).click();
			break;
		}
		
		}*/
		
		
		//for(WebElement li:l) {
			//System.out.println(li.getText());
		
		
		WebDriver driver =new ChromeDriver();
		driver.get("www.bjs.com");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@type='search']")).sendKeys("water");
		Thread.sleep(5000);
		List<WebElement> l= driver.findElements(By.xpath("//div[@class='list list-group']"));
		System.out.println(l.size());
		}
	}

