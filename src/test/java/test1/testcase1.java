package test1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class testcase1 {

	
	public static void main (String[] args) {
		
		//ChromeDriver cd= new ChromeDriver();
		
		WebDriver d= new ChromeDriver();  //launch browser
		
		//WebDriver d= new EdgeDriver();
		
		d.get("https://demo.nopcommerce.com/");
		
		//https://demo.nopcommerce.com/
		d.manage().window().maximize();
		
		//tag #id
		//d.findElement(By.cssSelector("input#small-searchterms")).sendKeys("babyfrocks");
		
		//tag.class
		//d.findElement(By.cssSelector("input.search-box-text")).sendKeys("babyfrocks");
		
		//tag [attribute='value']
		//d.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("babyfrocks");
		
		
		//tag.classname[attribute='value']
		
		d.findElement(By.cssSelector("input.search-box-text[placeholder='Search store']")).sendKeys("dresses");
		
		
		//tag.classname[attribute="value"]
		
		
		//----------------xpath
		
		
		
		
	}
	
	

}
