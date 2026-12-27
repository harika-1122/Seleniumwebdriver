package Webdrivermethods;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class brokenlinksdemo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();	
				driver.get("http://deadlinkcity.com/");
				driver.manage().window().maximize();
		
		//capture all links from website
		List<WebElement> link= driver.findElements(By.tagName("a"));
		System.out.println();
		int noofbrokenlinks=0;
	
		for(WebElement linkele:link)
		{
		String hrefvalue=linkele.getAttribute("href");
		
		if(hrefvalue==null || hrefvalue.isEmpty())
		{
			System.out.println("href attribute is null or empty");
			continue;
		}
	
		//hit URL to server
		try
		{
		URL linkurl=new URL(hrefvalue); //convert href value from string to URL formate
		HttpURLConnection conn=(HttpURLConnection) linkurl.openConnection();//connect to server and sent request to the server
		conn.connect();
		
		if(conn.getResponseCode()>=400) 
		{
		System.out.println("broken link");
		noofbrokenlinks++;
		}
		else
		{
		System.out.println("not a broken link");
		}
		}
		
		catch(Exception e)
		{
			}
	}
	
System.out.println("no of broken links are:" +noofbrokenlinks);

	}	
}

