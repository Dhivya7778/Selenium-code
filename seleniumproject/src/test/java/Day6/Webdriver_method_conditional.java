package Day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webdriver_method_conditional {
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver c=new ChromeDriver();
		c.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		c.manage().window().maximize();
		Thread.sleep(5000);
		
		//isDisplayed()
		//Approach 1
		WebElement b=c.findElement(By.xpath("//h1[text()='Register']"));// 'findElement' -> return type because 'WebElement'
		System.out.println(b.isDisplayed());
		//Approach 2
		boolean ab=c.findElement(By.xpath("//h1[text()='Register']")).isDisplayed();
		System.out.println(ab);
		
		
		//isEnabled()
		//Approach 1
		WebElement b1=c.findElement(By.xpath("//input[contains(@id,'FirstName')]")); // 'findElement' -> return type because 'WebElement'
		System.out.println(b1.isEnabled());
		//Approach 2
		boolean b2=c.findElement(By.xpath("//input[contains(@id,'FirstName')]")).isEnabled(); // 'findElement' -> return type because 'WebElement'
		System.out.println(b2);
		
		//isSelected()
		//Approach 1
		System.out.println("before selection");
		WebElement b3=c.findElement(By.xpath("//input[@id='gender-male']"));// 'findElement' -> return type because 'WebElement'
		System.out.println(b3.isSelected());
		
		System.out.println("after selection");
		b3.click();
		boolean b5=c.findElement(By.xpath("//input[@id='gender-male']")).isSelected();
		System.out.println(b5);
		
		//Approach 2
		boolean b4=c.findElement(By.xpath("//input[@value=\"true\" and @id=\"NewsLetterSubscriptions_0__IsActive\"]")).isSelected();
		System.out.println(b4);
		
	}

}
