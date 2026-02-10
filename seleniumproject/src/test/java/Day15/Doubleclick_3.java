package Day15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Doubleclick_3 {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement f1=driver.findElement(By.xpath("//input[@id=\"field1\"]"));
		f1.clear();
		f1.sendKeys("Dhivya");
		
		WebElement but=driver.findElement(By.xpath("//button[text()='Copy Text']"));
		
		//Actions class
		Actions act=new Actions(driver);
		act.doubleClick(but).perform();
		
		//validation
		WebElement f2=driver.findElement(By.xpath("//input[@id=\"field2\"]"));
		String s1=f2.getAttribute("value");
		
		System.out.println(s1);
		
		if(s1.equals("Dhivya"))
		{
			System.out.println("passed");
		}
		else
		{
			System.out.println("Testing failed");
		}
		
		
	}

}
