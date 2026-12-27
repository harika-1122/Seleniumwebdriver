package Webdrivermethods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Dropdowns {

	
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
				
				driver.get("https://testautomationpractice.blogspot.com/");
				driver.manage().window().maximize();
				
			WebElement drpcountryele=	driver.findElement(By.xpath("//select[@id='country']"));
			Select drp= new Select(drpcountryele);
			
			//select option from dropdown
			
			drp.selectByVisibleText("France");
			drp.selectByValue("japan");
			drp.selectByIndex(3);
			
			
			
			//to capture the total number of options 
			
			List<WebElement> drpoptions=drp.getOptions();
			System.out.println(drpoptions.size());
			
			//printing the options
			
			/*for(int i=0;i<drpoptions.size();i++)
			{
				System.out.println(drpoptions.get(i).getText());
				
				
				
				
			}*/
			
			//enhanced for loop
			for(WebElement op:drpoptions)
			{
				System.out.println(op.getText());
			}
			
			
			
			
				
				
				
				
				
}
}