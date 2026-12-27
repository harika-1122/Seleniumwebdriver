package Webdrivermethods;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascriptexecutorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//WebDriver driver= new ChromeDriver();
ChromeDriver driver =new ChromeDriver();
driver.get("https://testautomationpractice.blogspot.com");

WebElement inputname= driver.findElement(By.xpath("//input[@id='name']"));

//passing the text into text box

//JavascriptExecutor js= (JavascriptExecutor)driver;
JavascriptExecutor js=driver;
js.executeScript("arguments[0].setAttribute('value','Harika')",inputname);


//Clicking on the element- alternate of Click()
WebElement radiobtn = driver.findElement(By.xpath("//input[@id='male']"));
js.executeScript("arguments[0].click()",radiobtn);

//scrolling
js.executeScript("window.scrollBy(0,1500)","");
System.out.println(js.executeScript("return  window.pageYoffset;"));

	}

}
