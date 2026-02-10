package Day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_xpathaxes {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver axes=new ChromeDriver();
		axes.get("https://testautomationpractice.blogspot.com/");
		axes.manage().window().maximize();
		// child::
        axes.findElement(By.xpath("//div[@class=\"form-group\"]/child::input[1]")).sendKeys("Dhivya");

        //following::
        axes.findElement(By.xpath("//input[@placeholder=\"Enter Name\"]/following::input")).sendKeys("abc@gmail.com");
        
        //following-sibling::
        axes.findElement(By.xpath("//input[@placeholder=\"Enter Name\"]/following-sibling::input[2]")).sendKeys("9876543210");
        
        //descendant::
        axes.findElement(By.xpath("//div[@itemprop=\"blogPost\"]/descendant::textarea")).sendKeys("Bangalore");
        
        //preceding-sibling::
        axes.findElement(By.xpath("//label[@for=\"female\"]/preceding-sibling::input")).click();
        
        //preceding::
        axes.findElement(By.xpath("//input[@class=\"wikipedia-search-button\"]/preceding::input[1]")).sendKeys("automate");
        
         //ancestor
        //parent
        
        
	}
}
