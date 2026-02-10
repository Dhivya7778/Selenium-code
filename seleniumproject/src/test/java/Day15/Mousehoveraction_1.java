package Day15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mousehoveraction_1 {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement pointme=driver.findElement(By.xpath("//button[text()='Point Me']"));
		WebElement laptop=driver.findElement(By.xpath("//a[text()='Laptops']"));
		
		//mouse hover actions
		Actions act=new Actions(driver);
		act.moveToElement(pointme).moveToElement(laptop).click().build().perform();
		
		
	}
	
}
