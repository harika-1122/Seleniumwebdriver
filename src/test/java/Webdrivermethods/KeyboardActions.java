package Webdrivermethods;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.opencart.com");


WebElement reglink=driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[normalize-space()='Features']"));
Actions act=new Actions(driver);

//control + reglik
act.keyDown(Keys.CONTROL).click(reglink).keyUp(Keys.CONTROL).perform();

List<String> ids=new ArrayList(driver.getWindowHandles());

//registration page
driver.switchTo().window(ids.get(1));

driver.findElement(By.xpath("//a[@class='btn btn-link navbar-btn']")).click();

//Home page
driver.switchTo().window(ids.get(0));

 
	}
}


