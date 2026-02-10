package Day17;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascriptexecutor_4_scrollbar {
	public static void main(String[] args) throws InterruptedException
	{
      WebDriver driver=new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://testautomationpractice.blogspot.com/");
      JavascriptExecutor js=(JavascriptExecutor)driver;
      
      //scroll page to end of webpage
      js.executeScript("window.scrollBy(0, document.body.scrollHeight);");
      System.out.println(js.executeScript("return window.pageYOffset;"));
      
      Thread.sleep(3000);
      
      //scroll page to start of webpage
      js.executeScript("window.scrollBy(0, -document.body.scrollHeight);");
      System.out.println(js.executeScript("return window.pageYOffset;"));
	
	}

}
