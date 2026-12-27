package Webdrivermethods;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
public class ZoominZoomoutjs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://testautomationpractice.blogspot.com");

JavascriptExecutor js= (JavascriptExecutor)driver;
js.executeScript("document.body..style.zoom='50%'");
	}

}
