package Day12;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTable_2 {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//3) read data from specific row and column(eg: 3rd row 2nd column)
		String data=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr[4]/td[2]")).getText();
		System.out.println(data);
		
		
		//4) read data based on condition(read book names whose author name is mukesh)
		//1)find Total no.of rows in table
	     List<WebElement> list1=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tr"));
	     int rows=list1.size();
	     System.out.println(rows);
	     
		for(int i=2; i<=rows;i++)
		{
			String au_name=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+i+"]//td[2]")).getText();
			if(au_name.equals("Mukesh"))
			{
				String book_name=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+i+"]//td[1]")).getText();
				System.out.println("Book by mukesh: "+ book_name);
			}
		}
		
		
		
	}

}
