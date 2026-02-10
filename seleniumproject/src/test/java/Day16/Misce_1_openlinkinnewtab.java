package Day16;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Misce_1_openlinkinnewtab {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		Actions act=new Actions(driver);
		
		WebElement gmail_link=driver.findElement(By.xpath("//a[text()='Gmail']"));
		act.keyDown(Keys.CONTROL).click(gmail_link).keyUp(Keys.CONTROL).perform();
		
		
	}

}
