package Webdrivermethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class datepickers {
public static void main(String args[])
{
WebDriver driver= new ChromeDriver();
driver.get("https://jqueryui.com/datepicker");
driver.manage().window().maximize();

//switch to frame
driver.switchTo().frame(0);

//Method1:select date using sendkeys
//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("22/08/2026");

//method2:using datepicker
String day="22";
String month="August";
String year="2031";

driver.findElement(By .xpath("//input[@id='datepicker']")).click();

//select month and year
while(true) {

String currentmonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
String currentyear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
if(currentmonth.equals(month) && currentyear.equals(year)) {
	System.out.println("month and year selected:"+month +year  );
	break;
}
driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
//
}
//select date from table
List <WebElement> alldates =driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td//a"));

for(WebElement dtp:alldates) {
	if(dtp.getText().equals(day) )
	{
		dtp.click();
		break;
	}
}
}
}
