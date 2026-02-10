package Day12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTable_5 {
	public static void main(String[] args)
	{
     WebDriver driver=new ChromeDriver();
     driver.get("https://testautomationpractice.blogspot.com/");
     driver.manage().window().maximize();
     //1)find Total no.of rows in table
     List<WebElement> list1=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tr"));
     int rows=list1.size();
     System.out.println(rows);
     //2)find Total no.of columns in table
     List<WebElement> list2=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tr[1]/th"));
     int columns=list2.size();
     System.out.println(columns);
     //6)Read all data from table
     
     for(int r=2;r<=rows;r++)
     {
    	 for(int c=1; c<=columns;c++) 
    	 {
    		 String data=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]/td["+c+"]")).getText();
    		 System.out.print(data+"\t");
    	 }
    	 System.out.println( );
     }
     
   

	}


}
