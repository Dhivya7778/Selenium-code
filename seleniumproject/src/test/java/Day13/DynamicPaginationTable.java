package Day13;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicPaginationTable {
public static void main(String[] args) throws InterruptedException
{
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://testautomationpractice.blogspot.com/");

//1)find Total number of pages
List<WebElement> list=driver.findElements(By.xpath("//ul[@class=\"pagination\"]/li"));
int total_pages=list.size();
System.out.println(total_pages);

//2) click on each page, till it reaches the end
for(int p=1; p<=4; p++)
{
	Thread.sleep(5000);
	if(p>1) 
	{
		driver.findElement(By.xpath("//ul[@class=\"pagination\"]/li["+p+"]/a")).click();
	}
}

//3)Read all the data in each page from the table
//a)to find no of rows in a page
List<WebElement> rows=driver.findElements(By.xpath("//div[@class=\"table-container\"]/table[@id=\"productTable\"]/tbody/tr"));
int total_rows=rows.size();
System.out.println(total_rows);

//b)to find column size in a page
List<WebElement> columns=driver.findElements(By.xpath("//div[@class=\"table-container\"]/table[@id=\"productTable\"]/tbody/tr[1]/td"));
int total_columns=columns.size();
System.out.println(total_columns);


/*
//c)reading data from each page
for (int r=1; r<=total_rows; r++)
{
for(int c=1; c<=total_columns-1;c++)
{
   List<WebElement> data=driver.findElements(By.xpath("//div[@class=\"table-container\"]/table[@id=\"productTable\"]/tbody/tr["+r+"]/td["+c+"]"));
   String all_data=data.get(c).getText();
   System.out.println(all_data);
}
}
*/
}
}
