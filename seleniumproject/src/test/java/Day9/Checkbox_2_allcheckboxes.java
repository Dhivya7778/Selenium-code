package Day9;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox_2_allcheckboxes {
	public static void main(String[] args)
	{
	WebDriver z=new ChromeDriver();
	z.get("https://testautomationpractice.blogspot.com/");
	z.manage().window().maximize();
	List<WebElement> days=z.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
	for(int i=0; i<days.size(); i++)
	{
		days.get(i).click();
	}
	//enhanced for loop
	/*
	 for(WebElement day:days)
	 {
        day.click();
	 */
	
	}

}
