package Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Locators_1_xpath {
	
		public static void main(String[] args)
	{
	WebDriver e=new ChromeDriver();
	e.get("https://www.saucedemo.com/");
	e.manage().window().maximize();
	// absolute xpath using selectorshub
	e.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/form[1]/div[1]/input[1]")).sendKeys("standard_user");
	// relative xpath using selectorshub
	e.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
	// relative xpath using sing attribute
	e.findElement(By.xpath("//input[@id='login-button']")).click();
	//relative xpath using multiple attribute
	e.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-bike-light\"][@name=\"add-to-cart-sauce-labs-bike-light\"]")).click();
	//relative xpath using 'and' operator
	e.findElement(By.xpath("//*[@name=\"add-to-cart-sauce-labs-bolt-t-shirt\" and @id=\"add-to-cart-sauce-labs-bolt-t-shirt\"]")).click();
	//relative xpath using 'or' operator
	e.findElement(By.xpath("//*[@class='btn btn_primary' or @id='add-to-cart-sauce-labs-fleece-jacket']")).click();
	//relative xpath using innertext with text()
	boolean status=e.findElement(By.xpath("//*[text()='Products']")).isDisplayed();
	System.out.println(status);

	//relative xpath using getText()
	String s1=e.findElement(By.xpath("//div[@class='app_logo']")).getText();
	System.out.println(s1);

	//relative xpath using contains()
	boolean s2= e.findElement(By.xpath("//*[contains(@class, 'cart')]")).isDisplayed();
	System.out.println(s2);

	//relative xpath using starts-with
	//boolean s3= e.findElement(By.xpath("//*[starts-with(@span, 'Prod')]")).isDisplayed();
	//System.out.println(s3);


	// chained xpath
	String s4=e.findElement(By.xpath("//div[@class=\"header_container\"]/div[2]/span")).getText();
	System.out.println(s4);
	}
	}



