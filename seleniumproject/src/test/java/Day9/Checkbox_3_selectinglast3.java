package Day9;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox_3_selectinglast3 {
	public static void main(String[] args)
	{
	WebDriver y=new ChromeDriver();
	y.get("https://testautomationpractice.blogspot.com/");
	y.manage().window().maximize();
	List<WebElement> days=y.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
	for(int i=days.size()-1; i>days.size()-4;i--)
	{
		days.get(i).click();
    }
	
	}
	
}
