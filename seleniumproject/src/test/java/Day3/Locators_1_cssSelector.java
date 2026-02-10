package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//cssSelector
public class Locators_1_cssSelector {
	public static void main(String[] args) throws InterruptedException
	{
		
		WebDriver wb=new ChromeDriver();
		wb.get("https://demo.nopcommerce.com/");
		wb.manage().window().maximize();
		
		//1)tagName and Id
		wb.findElement(By.cssSelector("input#small-searchterms")).sendKeys("books");
		//(or)wb.driver(By.cssSelector("#small-searchterms")).sendKeys("books");
		
		//2)tagName and className
		 wb.findElement(By.cssSelector("button.button-1")).click(); // when there is space in className, we can write only the first half of name. So instead of "button-1 search-box-button" , we write only "button-1"
		//(or) wb.findElement(By.cssSelector(".button-1")).click();
				Thread.sleep(5000);
				
		
		//3)tagName and attribute
		wb.findElement(By.cssSelector("input[type=\"checkbox\"]")). click(); // we cannot use directly double quotes inside another double quotes
		// (or) wb.findElement(By.cssSelector("[type=\"checkbox\"]")). click();
	    // (or) wb.findElement(By.cssSelector("input[type='checkbox']")). click();
		// (or) wb.findElement(By.cssSelector("[type='checkbox']")). click();
		Thread.sleep(5000);

		
		//4)tagName className attribute
		wb.findElement(By.cssSelector("input.newsletter-subscribe-text[placeholder=\"Enter your email here...\"]")).sendKeys("abc@gmail.com");
		//(or) wb.findElement(By.cssSelector(".newsletter-subscribe-text[placeholder=\"Enter your email here...\"]")).sendKeys("abc@gmail.com");
		//(or) wb.findElement(By.cssSelector("input.newsletter-subscribe-text[placeholder='Enter your email here...']")).sendKeys("abc@gmail.com");
		//(or)wb.findElement(By.cssSelector(".newsletter-subscribe-text[placeholder='Enter your email here...']")).sendKeys("abc@gmail.com");
		
		
		wb.findElement(By.cssSelector("button.button-1[type='button']")).click();  // when there is space in className, we can write only the first half of name. So instead of "button-1 newsletter-subscribe-button" , we write only "button-1"
		// (or) wb.findElement(By.cssSelector(".button-1[type='button']")).click();
		// (or) wb.findElement(By.cssSelector("button.button-1[type=\"button\"]")).click();
		// (or) wb.findElement(By.cssSelector(".button-1[type=\"button\"]")).click();
		
		
	}

}
