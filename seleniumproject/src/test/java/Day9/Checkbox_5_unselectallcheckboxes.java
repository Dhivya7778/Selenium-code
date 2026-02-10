package Day9;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox_5_unselectallcheckboxes {
	
	public static void main(String[] args) throws InterruptedException
	{
	WebDriver w=new ChromeDriver();
	w.get("https://testautomationpractice.blogspot.com/");
	w.manage().window().maximize();
	List<WebElement> da=w.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
	for(int i=0; i<da.size(); i++)
	{
		da.get(i).click();
	}
	Thread.sleep(3000);
	
	//unselect checkboxes
	for(int i=0; i<da.size(); i++)
	{
		if(da.get(i).isSelected())
		{
		da.get(i).click();
		}
	}
	
	}

}
