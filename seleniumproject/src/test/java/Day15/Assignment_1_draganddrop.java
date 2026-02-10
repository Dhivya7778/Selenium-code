package Day15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_1_draganddrop {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		//Actions class
		Actions act=new Actions(driver);
		
		WebElement bankdrag=driver.findElement(By.xpath("//div[@id=\"products\"]//li[5]/a"));
		WebElement bankdrop=driver.findElement(By.xpath("//ol[@id=\"bank\"]/li[@class=\"placeholder\"]"));
		
		act.dragAndDrop(bankdrag,bankdrop).perform();
		
		WebElement debdrag=driver.findElement(By.xpath("//div[@id=\"products\"]//li[2]/a"));
		WebElement debdrop=driver.findElement(By.xpath("//ol[@id=\"amt7\"]/li[@class=\"placeholder\"]"));
		
		act.dragAndDrop(debdrag, debdrop).perform();
		
		WebElement salesdrag=driver.findElement(By.xpath("//div[@id=\"products\"]//li[6]/a"));
		WebElement salesdrop=driver.findElement(By.xpath("//ol[@id=\"loan\"]/li[@class=\"placeholder\"]"));
		
		act.dragAndDrop(salesdrag, salesdrop).perform();
		
		WebElement credrag=driver.findElement(By.xpath("//div[@id=\"products\"]//li[4]/a"));
		WebElement credrop=driver.findElement(By.xpath("//ol[@id=\"amt8\"]/li[@class=\"placeholder\"]"));
		
		act.dragAndDrop(credrag, credrop).perform();
		
		//validation
		WebElement validate=driver.findElement(By.xpath("//div[@class=\"table4_result\"]/a"));
		String s2=validate.getText();
		System.out.println(s2);
		
		if(s2.equals("Perfect!"))
		{
			System.out.println("Testing passed");
		}
		else
		{
			System.out.println("Testing failed");
		}
		
		
		
	}

}
