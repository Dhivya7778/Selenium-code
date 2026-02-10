package Day9;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Normalalert {
	public static void main(String[] args)
	{
		WebDriver d=new ChromeDriver();
		d.get("https://testautomationpractice.blogspot.com/");
		d.manage().window().maximize();
		d.findElement(By.xpath("//button[text()='Simple Alert']")).click();
		Alert simplealert=d.switchTo().alert();
		String s= simplealert.getText();
		System.out.println(s);
		if(s.equals("I am an alert box!"))
		{
			simplealert.accept();
			System.out.println("Validation passed");
		}
		else 
		{
			System.out.println("Validation failed");
		}
		d.close();
		
	}

}
