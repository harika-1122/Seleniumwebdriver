package Webdrivermethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class fileupload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
driver.manage().window().maximize();

//single file upload 
driver.findElement(By.xpath("")).sendKeys("path");
if(driver.findElement(By.xpath("")).getText().equals("Test1.txt"))
System.out.println("FileUploaded");


	//multiple files
	String file1="\\test1.txt";
	String file2="\\test2.txt";
	
	driver.findElement(By.xpath("")).sendKeys(file1+"\n"+file2);
	
	//count number of files uploaded
	
	//int nooffilesuploaded=driver.findElements(By.xpath("")).size();
	
	
	
	
	
	}

}
