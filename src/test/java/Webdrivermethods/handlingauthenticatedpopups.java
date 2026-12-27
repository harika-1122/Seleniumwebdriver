package Webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlingauthenticatedpopups {
public static void main(String[] args) {
	WebDriver driver= new ChromeDriver();
	
	driver.get("https://admin:admin@the-internet.herokuapp.com/javascript_alerts");//username:pwd to be injected in the url
	
}
}
