package Webdrivermethods;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getmethods {
public static void main (String[] args) {
	WebDriver d= new ChromeDriver();
	d.get("http://www.w3schools.com/tags/tryit.asp?filename=tryhtml_link_target");
	//System.out.println(d.getTitle());
	//System.out.println(d.getPageSource());
	String s= d.getWindowHandle();
    System.out.println("Window ID:" +s);
    
    d.findElement(By.cssSelector("a[href=https://www.w3schools.com]")).click();
    Set<String> windowids=d.getWindowHandles();
    System.out.println(windowids);
}
}
