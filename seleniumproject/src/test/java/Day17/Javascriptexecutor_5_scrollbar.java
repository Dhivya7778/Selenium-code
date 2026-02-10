package Day17;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascriptexecutor_5_scrollbar {
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
		//minimize window without using javascript executor
		driver.manage().window().minimize();
		
		//maximize window without using javascript executor
		driver.manage().window().maximize();
		
        Thread.sleep(3000);

		
		//set page size
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("document.body.style.zoom='50%'");
		
        Thread.sleep(3000);

		js.executeScript("document.body.style.zoom='80%'");
		
		
	}
	

}
