package Day17;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascriptexecutor_2_scrollbar {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		//1)scroll page using pixels
		js.executeScript("window.scrollBy(0,1500);");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
	}

}
