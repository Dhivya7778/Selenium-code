package Day14;

//user defined month used in entire program if multiple time we have date picker
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Datepicker_11 {
	//user defined method
	static void selectmonthandyear(WebDriver driver, String month, String year)
	{
		 //select month and year
		int y=Integer.parseInt(year);
		 driver.findElement(By.xpath("//input[@id=\"datepicker\"]")).click(); //opens date picker
		if(y>= 2026)
		 {
		 while(true) 
		 {
			 String current_month=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-month\"]")).getText();
			 String current_year=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-year\"]")).getText();
			 
			 if(current_month.equals(month) && current_year.equals(year))
			 {
				 break;
			 }
			 
			 driver.findElement(By.xpath("//span[@class=\"ui-icon ui-icon-circle-triangle-e\"]")).click();
			 
		 }
		 }
		 else// if y< 2026, this loop will work
		 {
			 
			 while(true) 
			 {
				 String current_month=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-month\"]")).getText();
				 String current_year=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-year\"]")).getText();
				 
				 if(current_month.equals(month) && current_year.equals(year))
				 {
					 break;
				 }
				 
				 driver.findElement(By.xpath("//span[@class=\"ui-icon ui-icon-circle-triangle-w\"]")).click();
				 
			 }
			 
		 }
		 
		
	}
	
	
	static void selectdate(WebDriver driver, String date)
	{
		//select the date 
		 List<WebElement> dates=driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]/tbody/tr/td/a"));
		 for(WebElement dt:dates)
		 {
         if(dt.getText().equals(date))
         {
       	  dt.click();
       	  break;
         }
         }
		
	}
	
	//main method
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		driver.switchTo().frame(0);
		
		//method 2) using date picker
		selectmonthandyear(driver, "May", "2026" );
		selectdate(driver,"20");
	     }

}
