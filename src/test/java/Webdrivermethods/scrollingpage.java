package Webdrivermethods;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scrollingpage {
public static void main (String[] args){
	
	ChromeDriver driver= new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com");
	driver.manage().window().maximize();
	
	//scroll down page by pixel number
	
	JavascriptExecutor js =driver;
	js.executeScript("window.scrollBy(0,1500)","");
	System.out.println(js.executeScript("return window.pageYOffset;"));
	
	//scroll the page till element visible
	
	WebElement ele= driver.findElement(By.xpath("//h2[text()='ShadowDOM']"));
	js.executeScript("arguements[0].scrollIntoview();",ele);
	System.out.println(js.executeScript("return window.pageYOffset;"));
	
	//scroll till end of the page
	js.executeScript("window.ScrollBy(0,document.body.scrollHeight)");
	System.out.println(js.executeScript("return window.pageYoffset;"));

	//scrolling up to initial position
	
	js.executeScript("window.ScrollBy(0,-document.body.scrollHeight)");
 
}
}
