package Webdrivermethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class statictable {
	public static void main(String args[]) throws InterruptedException
	{
		WebDriver driver =new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//total number of rows in the table
		
		int rows= driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();  //multiple tables
		//int rows= driver.findElements(By.tagname("tr")).size();  // single table
		System.out.println("number of rows:"+rows);
		
		
		//total number of columns in the table
		int columns= driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("number of columns:"+columns);
		
		//selected row randomly 5 throw first column
		
		
		String bookname= driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println("Book name is :"+bookname);
		//read data from all the rows and columns
		
		for(int r=2;r<=rows;r++)
		{ 
			for(int c=1;c<=columns;c++)
			{
				String v=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.println(v+ "\t");
			}
			System.out.println();
		}
		
		//read book names if author is mukesh conditional
		for(int r=2;r<=rows;r++)
		{
			String Authorname= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			if(Authorname.equals("Mukesh"))
			{
				String booknm= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				System.out.println(booknm+"\t"+Authorname);
			}
		}
		//to find the total number prices of books
		
		int total=0;
		for(int r=2;r<=rows;r++)
		{
			String price= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
		total=total+Integer.parseInt(price);
		}System.out.println(+total);
	}
}
		
	
	
