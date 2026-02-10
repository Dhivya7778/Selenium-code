package Day17;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascriptexecutor_1_sendkeys_click {
	public static void main(String[] args)
	{
		//method 1
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		
		/* 
		 //method 2
		 ChromeDriver diver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://testautomationpractice.blogspot.com/");
		 JavascriptExecutor js=driver;
		
		 */
		
		//1) Alternate for sendKeys()
		WebElement first_name=driver.findElement(By.xpath("//input[@placeholder=\"Enter Name\"]"));
		js.executeScript("arguments[0].setAttribute('value', 'Dhivya')", first_name);
		
		//2)Alternate for click()
		WebElement female_radio=driver.findElement(By.xpath("//input[@id=\"female\"]"));
		js.executeScript("arguments[0].click()", female_radio);
		
		
	}

}
