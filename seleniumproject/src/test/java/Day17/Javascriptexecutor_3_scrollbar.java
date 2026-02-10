package Day17;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascriptexecutor_3_scrollbar {
public static void main(String[] args)
{
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://testautomationpractice.blogspot.com/");
JavascriptExecutor js=(JavascriptExecutor)driver;


//scroll page by locating an element
WebElement ele=driver.findElement(By.xpath("//h2[text()='Static Web Table']"));
js.executeScript("arguments[0].scrollIntoView();", ele);
System.out.println(js.executeScript("return window.pageYOffset;"));


}
	
}
