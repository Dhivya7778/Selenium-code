package Day2;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


//https://www.saucedemo.com/

public class Locators_4_Assignment {
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver t=new ChromeDriver();
		t.manage().window().maximize();
		t.get("https://www.saucedemo.com/");
		t.findElement(By.id("user-name")).sendKeys("standard_user");
		t.findElement(By.name("password")).sendKeys("secret_sauce");
		Thread.sleep(3000);
		//List<WebElement> v1=t.findElements(By.className("submit-button btn_action"));
		//List<WebElement> v2=t.findElements(By.tagName("div"));
		t.findElement(By.name("login-button")).click();
		String title=t.getCurrentUrl();
		System.out.println(title);
		Thread.sleep(3000);
		if(title.equals("https://www.saucedemo.com/inventory.html"))
		{
			System.out.println("Login Successful");
		}
		else
		{
			System.out.println("Login failed");
		}
		t.findElement(By.partialLinkText("Open Menu")).click();
		
		
		//t.quit();
		
	}

}
