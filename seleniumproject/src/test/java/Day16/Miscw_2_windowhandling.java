package Day16;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Miscw_2_windowhandling {
	
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.orangehrm.com/");
		//Actions class
		Actions act=new Actions(driver);
	
        WebElement book_demo=driver.findElement(By.xpath("//button[text()='Book a Free Demo']"));
        act.keyDown(Keys.CONTROL).click(book_demo).keyUp(Keys.CONTROL).perform();
        
        Set<String> win=driver.getWindowHandles();
        List<String> ids=new ArrayList<String>(win);
        driver.switchTo().window(ids.get(1));
        
        
		
	}

}
