package Day15;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Rightclick_2 {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		
		//right click
		WebElement Right_click=driver.findElement(By.xpath("//span[text()='right click me']"));
	    //Actions class
		Actions act=new Actions(driver);
		//contextClick(element)
		act.contextClick(Right_click).perform();
		//selecting an option after right click
		driver.findElement(By.xpath("//ul[@class=\"context-menu-list context-menu-root\"]/li[5]/span")).click();
		// handling alert window
		Alert rec=driver.switchTo().alert();
		String s=rec.getText();
		rec.accept();
		System.out.println(s);
	}

}
