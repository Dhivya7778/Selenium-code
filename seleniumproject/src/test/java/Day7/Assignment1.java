package Day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Assignment1 {
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver e=new EdgeDriver();
		e.get("https://www.saucedemo.com/");
		e.manage().window().maximize();
		e.findElement(By.xpath("//input[@placeholder=\"Username\"]")).sendKeys("standard_user");
		e.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("secret_sauce");
		e.findElement(By.xpath("//input[@data-test=\"login-button\"]")).click();
		e.findElement(By.name("add-to-cart-sauce-labs-backpack")).click();
		Thread.sleep(3000);
		e.findElement(By.className("shopping_cart_link")).click();
		e.findElement(By.xpath("//button[text()='Checkout']")).click();
		e.findElement(By.xpath("//*[@placeholder=\"First Name\"]")).sendKeys("Ramya");
		e.findElement(By.xpath("//*[@placeholder=\"Last Name\"]")).sendKeys("Thangavel");
		e.findElement(By.xpath("//*[@placeholder=\"Zip/Postal Code\"][@data-test=\"postalCode\"]")).sendKeys("560010");
		e.findElement(By.id("continue")).click();
		e.findElement(By.xpath("//*[text()='Finish']")).click();
		Thread.sleep(5000);
		e.findElement(By.name("back-to-products")).click();
		e.findElement(By.id("react-burger-menu-btn")).click();
		e.findElement(By.id("logout_sidebar_link")).click();
		String s=e.getCurrentUrl();
		if(s.equals("https://www.saucedemo.com/"))
		{
			System.out.println("passed");
		}
		else
		{
           System.out.println("failed");
		}
		
	   e.close();
		
	}

}
