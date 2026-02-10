package Day2;

import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Locators_1 {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//1)id(String)
		//driver.findElement(By.id("small-searchterms")).sendKeys("Mobile");
		
		//2)name(String)
		//boolean result=driver.findElement(By.name("customerCurrency")).isDisplayed(); // boolean because isDisplayed() will return value either true or false
		//System.out.println(result);
		
		//3.1)linkText(String)
		//driver.findElement(By.linkText("Twitter")).click();
		
		//3.2)partialLinkText(String)
        //driver.findElement(By.partialLinkText("YouTu")).click(); // Instead of YouTube i am giving YouTu
		
		//4)tagName(String)
		//List <WebElement> count= driver.findElements(By.tagName("img"));
		//System.out.println(count.size());
		
		//5)className(String)
		List<WebElement> number= driver.findElements(By.className("menu__link"));
		System.out.println(number.size());
		
		driver.close();

	}

}
