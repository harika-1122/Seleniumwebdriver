package Webdrivermethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
public class Capturescreenshot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver =new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		
		//1)full page screenshot
	/*	TakesScreenshot ts=(TakesScreenshot)driver;
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		File targetfile=new File(System.getProperty("user.dir")+"\\Screenshots\\fullpage.png");
		
		//System.getProperty("user.dir")->return current project path dynamically
		
		sourcefile.renameTo(targetfile);
		*/
		
		/*
		//2)cature specific section
		WebElement specificsection=driver.findElement(By.xpath("");
		File sourcefile=specificsection.getScreenshotAs(OutputType.FILE);
		File targetfile=new File(System.getProperty("user.dir")+"\\Screenshots\\fullpage.png");
		sourcefile.renameTo(targetfile);
		*/
		//3)capture specific element
		
		WebElement specificelement=driver.findElement(By.xpath("");
		File sourcefile=specificelement.getScreenshotAs(OutputType.FILE);
		File targetfile=new File(System.getProperty("user.dir")+"\\Screenshots\\fullpage.png");
		sourcefile.renameTo(targetfile);
	}
