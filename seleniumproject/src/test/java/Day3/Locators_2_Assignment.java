package Day3;

/* https://www.saucedemo.com/

Opens browser
Logs in
Adds a product to cart
Opens cart
Logs out
*/
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Locators_2_Assignment {
	
	public static void main(String[] args) throws InterruptedException
	{
		//1) Opens browser and enter URL:  https://www.saucedemo.com/
		WebDriver w= new EdgeDriver();
		w.get("https://www.saucedemo.com/");
		w.manage().window().maximize();
		//2)Logs in
		w.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		w.findElement(By.cssSelector("input[placeholder=\"Password\"]")).sendKeys("secret_sauce");
		w.findElement(By.cssSelector("input.submit-button")).click();
		Thread.sleep(3000);
		//3) Adds a product to cart
		w.findElement(By.cssSelector("button[data-test=\"add-to-cart-sauce-labs-backpack\"]")).click();
		Thread.sleep(3000);
		//4) Opens cart
		w.findElement(By.cssSelector("a.shopping_cart_link")).click();
		Thread.sleep(3000);
		// continue shopping
		w.findElement(By.cssSelector("button#continue-shopping")).click();
		Thread.sleep(3000);
		// click on Hamburger
		w.findElement(By.cssSelector("button#react-burger-menu-btn")).click();
		Thread.sleep(3000);
		//5) Logs out
		w.findElement(By.cssSelector("a.bm-item[id=\"logout_sidebar_link\"]")).click();
		Thread.sleep(3000);
		
		String s= w.getTitle();
		System.out.println(s);
		if(s.equals("Swag Labs"))
		{
			System.out.println("passed");
		}
		else
		{
			System.out.println("failed");
		}
		
		w.close();
		
		
	}


}
