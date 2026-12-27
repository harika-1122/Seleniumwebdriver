package Webdrivermethods;


	import java.net.MalformedURLException;
	import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	public class windowhandles {

		public static void main(String[] args) throws MalformedURLException {
			WebDriver driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");  
driver.manage().window().maximize();
driver.findElement(By.xpath("")).click();
Set<String> windowID=driver.getWindowHandles();


//Approach 1
//converting set to list as in set we cannot access or extract individual ids
/*List<String> windowlist = new ArrayList(windowID);
String parentid=windowlist.get(0);
String childid=windowlist.get(1);

driver.switchTo().window(parentid);
System.out.println(driver.getTitle());
*/
//Approach 2  for multiple windows

for(String WinID:windowID)
{
	String title=driver.switchTo().window(WinID).getTitle()
			
			if()
			{
			}
	
	
}
			}



		}

	
	/*assignment
	https://testautomationpractice.blogspot.com/
		
1)provide some string search for it
2)count number of links
3)click on each link using for loop
4)get window ids for every browser window
5)close specific browser window*/
