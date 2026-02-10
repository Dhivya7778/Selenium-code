package Day9;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox_6_unselectlast3 {

	public static void main(String[] args) throws InterruptedException
	{
	WebDriver v=new ChromeDriver();
	v.get("https://testautomationpractice.blogspot.com/");
	v.manage().window().maximize();
	List<WebElement> day=v.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
	System.out.println(day);
	for(int i=day.size()-1; i>day.size()-4;i--)
	{
		day.get(i).click();
    }
	Thread.sleep(5000);
	//unselect checkbox
	for(int i=day.size()-1; i>day.size()-4;i--)
	{
		if(day.get(i).isSelected())
		{
		day.get(i).click();
		}
    }
	
	
	}
	
}
