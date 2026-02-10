package Day14;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Datepicker_2 {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		String requiredYear="2021";
		String requiredMonth="Jun";
		String requiredDate="20";
		
		driver.findElement(By.xpath("//input[@name=\"SelectedDate\"]")).click();
		WebElement monthDropDown=driver.findElement(By.xpath("//select[@class=\"ui-datepicker-month\"]"));
		Select selectMonth=new Select(monthDropDown);
		selectMonth.selectByVisibleText(requiredMonth);
		
		WebElement yearDropDown=driver.findElement(By.xpath("//select[@class=\"ui-datepicker-year\"]"));
		Select selectYear=new Select(yearDropDown);
		selectYear.selectByVisibleText(requiredYear);
		
		List<WebElement> dates=driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]/tbody/tr/td"));
		for(WebElement dt:dates)
		{
		if(dt.getText().equals(requiredDate))
		{
			dt.click();
			break;
		}
		}
	}

}
