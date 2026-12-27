package Webdrivermethods;



	
	import java.time.Duration;
	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;

	import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

	public class Bootstrapdropdown {
		
		
		public static void main(String[] args) {
			
			WebDriver driver=new ChromeDriver();
			
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
					
					driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
					driver.manage().window().maximize();
					
				
}}
