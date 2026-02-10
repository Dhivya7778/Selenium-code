package Day12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTable_3 {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//1)find Total no.of rows in table
	     List<WebElement> list1=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tr"));
	     int rows=list1.size();
	     System.out.println(rows);
	    
	    //5) Read all price and find total price
	     int Total_price=0;
		for(int i=2;i<=rows;i++)
		{
		String price=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+i+"]/td[4]")).getText();
		System.out.println(price);
		Total_price=Total_price+Integer.parseInt(price);
		
		}
		System.out.println(Total_price);
	}
	
}
