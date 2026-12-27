
package Webdrivermethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouseactions {
public static void main(String args[]) throws InterruptedException {
	
	WebDriver driver=new ChromeDriver();
	/*
	//mouseover
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	
	
	WebElement pointme= driver.findElement(By.xpath("//button[@class='dropbtn']"));
	WebElement Mobiles=driver.findElement(By.xpath("//a[normalize-space()='Mobiles']"));
	
	Actions act=new Actions(driver);
	act.moveToElement(pointme).moveToElement(Mobiles).click().build().perform();
	
	
	
	//right click
	
	driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
	driver.manage().window().maximize();
	
	WebElement rightclck=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
	
	
	Actions act= new Actions(driver);
	act.contextClick(rightclck).build().perform();
	driver.findElement(By.xpath("//span[normalize-space()='Copy']")).click();
	Thread.sleep(3000);
	driver.switchTo().alert().accept();
	
	//doubleclick
	
	WebElement box1=driver.findElement(By.xpath("//input[@id='field1']"));
	WebElement box2=driver.findElement(By.xpath("//input[@id='field2']"));
	box1.clear();
	box1.sendKeys("Harika");
	WebElement cpybtn=driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
	act.doubleClick(cpybtn).perform();
	
	
	String txt=box2.getAttribute("value");
	System.out.println("captured value:" +txt);
	if(txt.equals("Harika")) {
		System.out.println("Text copied");
	}else
		System.out.println("Text not copied");
		
	

//drag and drop


	WebElement dr=driver.findElement(By.xpath("//p[normalize-space()='Drag me to my target']"));
	WebElement dp=driver.findElement(By.xpath("//div[@id='droppable']"));
	act.dragAndDrop(dr, dp).perform();
	
	*/
	//Drag and drop by
	driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI");
	driver.manage().window().maximize();
	WebElement min=driver.findElement(By.xpath("//div[@class='price-range-block']//span[1]"));
	
	System.out.println("min location is:"+min.getLocation());
	Actions act= new Actions(driver);
	act.dragAndDropBy(min, 100, 0).perform();
	System.out.println("min location is:"+min.getLocation());

	WebElement max=driver.findElement(By.xpath("//div[@class='price-range-block']//span[2]"));
	
	System.out.println("max location is:"+max.getLocation());
	
	act.dragAndDropBy(max, -100, 0).perform();
	System.out.println("max location is:"+max.getLocation());
	}
}