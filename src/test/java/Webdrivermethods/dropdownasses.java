package Webdrivermethods;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownasses {

	
	public static void main(String args[]) {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().window().maximize();
		
		WebElement country=driver.findElement(By.id("country-list"));
		Select countrylist= new Select(country);
		
		countrylist.selectByValue("4");
		
		List<WebElement> cl= countrylist.getOptions();
		System.out.println("count of countries:" +cl.size());
		for(WebElement c:cl) {
			System.out.println(c.getText());
			
			
		}
		
	}
}
